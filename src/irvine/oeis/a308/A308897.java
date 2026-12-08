package irvine.oeis.a308;

import irvine.oeis.GreedySquareSpiral;

/**
 * A308897 Walk a rook along the square spiral numbered 1, 2, 3, ... (cf. A274640); a(n) = mex of earlier values the rook can move to.
 * rook can move to.
 * @author Gregory Morse
 */
public class A308897 extends GreedySquareSpiral {

  /** Construct the sequence. */
  public A308897() {
    super(1, 1, Rule.ROOK);
  }
}
