package irvine.oeis.a171;

import irvine.oeis.base.PathAreaTriangle;

/**
 * A171846 Triangle read by rows: T(n,k) is the number of peakless Motzkin paths of length n for which the area below the path is k (n&gt;=0, k&gt;=0).
 * @author Gregory Morse
 */
public class A171846 extends PathAreaTriangle {

  /** Construct the sequence. */
  public A171846() {
    super(1, true, Weight.AREA, n -> n * n / 4 - (n > 0 && (n & 1) == 0 ? 1 : 0));
  }
}
