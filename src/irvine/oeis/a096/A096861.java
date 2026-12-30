package irvine.oeis.a096;

import java.util.Collections;
import java.util.Set;

import irvine.math.z.Z;

/**
 * A096861 Function A062401(x) = phi(sigma(x)) = f(x) is iterated. Starting with n, a(n) is the largest term arising in trajectory.
 * @author Gregory Morse
 */
public class A096861 extends A096859 {

  @Override
  protected Z statistic(final Set<Z> values, final int tail) {
    return Collections.max(values);
  }
}
