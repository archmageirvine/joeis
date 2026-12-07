package irvine.oeis.a163;

import irvine.math.z.Z;

/**
 * A163529 The Y-coordinate of the n-th point in the Peano curve A163334.
 * @author Sean A. Irvine
 */
public class A163529 extends A163528 {

  @Override
  protected Z select(final long x, final long y) {
    return Z.valueOf(x);
  }
}
