package irvine.oeis.a245;

import irvine.math.z.Z;
import irvine.oeis.EndofunctionPowerPairs;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A245980 Number A(n,k) of pairs of endofunctions f, g on [n] satisfying g^k(f(i)) = f(i) for all i in [n]; square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals.
 * @author Gregory Morse
 */
public class A245980 extends UpperLeftTriangle {

  @Override
  public Z matrixElement(final int n, final int k) {
    return EndofunctionPowerPairs.fixedImage(n, k);
  }

  /** Construct the sequence. */
  public A245980() {
    super(0);
  }
}
