package irvine.oeis.a229;

import irvine.math.z.GeneralizedDelannoy;
import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A229142 Number A(n,k) of lattice paths from {n}^k to {0}^k using steps that decrement one component or all components by 1; square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals.
 * @author Gregory Morse
 */
public class A229142 extends UpperLeftTriangle {

  @Override
  public Z matrixElement(final int n, final int k) {
    return GeneralizedDelannoy.count(n, k);
  }
}
