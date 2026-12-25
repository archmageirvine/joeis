package irvine.oeis.a225;

import irvine.math.z.Z;
import irvine.oeis.recur.BoxBoundaryPaths;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A225094 Number A(n,k) of lattice paths without interior points from {n}^k to {0}^k using steps that decrement one component by 1; square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals.
 * @author Gregory Morse
 */
public class A225094 extends UpperLeftTriangle {

  @Override
  public Z matrixElement(final int n, final int k) {
    return BoxBoundaryPaths.count(n, k);
  }
}
