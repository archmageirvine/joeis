package irvine.oeis.a246;

import irvine.math.z.Z;
import irvine.oeis.EndofunctionPowerPairs;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A246070 Number A(n,k) of endofunctions f on [2n] satisfying f^k(i) = i for all i in [n]; square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals.
 * @author Gregory Morse
 */
public class A246070 extends UpperLeftTriangle {

  @Override
  public Z matrixElement(final int n, final int k) {
    return EndofunctionPowerPairs.fixesSubset(2 * n, k, n, false);
  }

  /** Construct the sequence. */
  public A246070() {
    super(0);
  }
}
