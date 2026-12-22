package irvine.oeis.a246;

import irvine.math.z.Z;
import irvine.oeis.EndofunctionPowerPairs;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A246072 Number A(n,k) of permutations p on [2n] satisfying p^k(i) = i for all i in [n]; square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals.
 * @author Gregory Morse
 */
public class A246072 extends UpperLeftTriangle {

  @Override
  public Z matrixElement(final int n, final int k) {
    return EndofunctionPowerPairs.fixesSubset(2 * n, k, n, true);
  }

  /** Construct the sequence. */
  public A246072() {
    super(0);
  }
}
