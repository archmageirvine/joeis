package irvine.oeis.a229;

import irvine.math.z.RookWalkCounts;
import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A229345 Number A(n,k) of lattice paths from {n}^k to {0}^k using steps that decrement one component or all components by the same positive integer; square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals.
 * @author Gregory Morse
 */
public class A229345 extends UpperLeftTriangle {

  @Override
  public Z matrixElement(final int n, final int k) {
    return RookWalkCounts.count(n, k, true);
  }
}
