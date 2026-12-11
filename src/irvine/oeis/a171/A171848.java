package irvine.oeis.a171;

import irvine.oeis.base.PathAreaTriangle;

/**
 * A171848 Triangle read by rows: T(n,k) is the number of peakless Motzkin paths of length n for which the area below the level steps (i.e., the sum of the altitudes of the level steps) is k (n&gt;=0, k&gt;=0).
 * @author Gregory Morse
 */
public class A171848 extends PathAreaTriangle {

  /** Construct the sequence. */
  public A171848() {
    super(1, true, Weight.LEVEL_AREA, n -> n * n / 8);
  }
}
