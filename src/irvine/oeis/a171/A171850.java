package irvine.oeis.a171;

import irvine.oeis.base.PathAreaTriangle;

/**
 * A171850 Triangle read by rows: T(n,k) is the number of peakless Motzkin paths of length n for which the area below the path minus the number of U-steps is k (n&gt;=0, k&gt;=0).
 * @author Gregory Morse
 */
public class A171850 extends PathAreaTriangle {

  /** Construct the sequence. */
  public A171850() {
    super(1, true, Weight.AREA_MINUS_UP, n -> (n - 1) * (n - 1) / 4);
  }
}
