package irvine.oeis.a059;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * A059080 Triangle A(n,m) of numbers of n-element T_0-antichains on a labeled m-set, m=0,...,2^n.
 * @author Gregory Morse
 */
public class A059080 extends A059048 {

  @Override
  protected Z scale(final Z count, final int n, final int m) {
    return count.multiply(Functions.FACTORIAL.z(m)).divide(Functions.FACTORIAL.z(n));
  }
}
