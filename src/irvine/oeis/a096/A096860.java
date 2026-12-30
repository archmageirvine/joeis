package irvine.oeis.a096;

import java.util.Set;

import irvine.math.z.Z;

/**
 * A096860 Function A062401(x) = phi(sigma(x)) = f(x) is iterated. Starting with n, a(n) is the count of distinct terms arising in the transient of this trajectory, that is: a(n) = A096859(n) - A095955(n).
 * @author Gregory Morse
 */
public class A096860 extends A096859 {

  @Override
  protected Z statistic(final Set<Z> values, final int tail) {
    return Z.valueOf(tail);
  }
}
