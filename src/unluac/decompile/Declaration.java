package unluac.decompile;

import unluac.parse.LLocal;

public class Declaration {

  public final String name;
  public final int begin;
  public final int end;
  public int register;
  public boolean tbc;
  
  /**
   * Whether this is an invisible for-loop book-keeping variable.
   */
  public boolean forLoop = false;
  
  /**
   * Whether this is an explicit for-loop declared variable.
   */
  public boolean forLoopExplicit = false;
  
  public boolean namedVararg = false;
  
  public Declaration(LLocal local, Code code) {
    int adjust = 0;
    if(local.start >= 1 && !opensLoopScope(local, code)) {
      Op op = code.op(local.start);
      if(op == Op.MMBIN || op == Op.MMBINI || op == Op.MMBINK || op == Op.EXTRAARG) {
        adjust--;
      }
    }
    this.name = local.toString();
    this.begin = local.start + adjust;
    this.end = local.end;
    this.tbc = false;
  }
  
  // For-loop state variables begin at the loop's prep, so a preceding MMBIN*/EXTRAARG isn't theirs.
  private static boolean opensLoopScope(LLocal local, Code code) {
    int first = local.start + 1;
    if(first > code.length()) return false;
    switch(code.op(first)) {
      case FORPREP:
      case FORPREP54:
      case FORPREP55:
      case TFORPREP54:
      case TFORPREP55:
        return true;
      case JMP52: {
        // 5.2/5.3 generic for: JMP to TFORCALL whose TFORLOOP jumps back to just after the JMP.
        int call = code.target(first);
        return call >= 1 && call < code.length()
          && code.op(call) == Op.TFORCALL && code.op(call + 1) == Op.TFORLOOP52
          && code.target(call + 1) == first + 1;
      }
      default:
        return false;
    }
  }

  public Declaration(String name, int begin, int end) {
    this.name = name;
    this.begin = begin;
    this.end = end;
  }
  
  public boolean isSplitBy(int line, int begin, int end) {
    int scopeEnd = end - 1;
    if(begin == end) begin = begin - 1;
    return this.begin >= line && this.begin < begin
      || this.end >= line && this.end < begin
      || this.begin < begin && this.end >= begin && this.end < scopeEnd
      || this.begin >= begin && this.begin <= scopeEnd && this.end > scopeEnd;
  }
  
}
