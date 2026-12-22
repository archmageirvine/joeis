package irvine.oeis.a245;

import irvine.math.z.Z;
import irvine.oeis.EndofunctionPowerPairs;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A245910 Number A(n,k) of pairs of endofunctions f, g on [n] satisfying f(g^k(i)) = f(i) for all i in [n]; square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals.
 * @author Gregory Morse
 */
public class A245910 extends UpperLeftTriangle {

  @Override
  public Z matrixElement(final int n, final int k) {
    return EndofunctionPowerPairs.invariant(n, k);
  }

  /** Construct the sequence. */
  public A245910() {
    super(0);
  }
}
