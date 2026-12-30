package irvine.oeis.a096;

import java.util.Collections;
import java.util.Set;

import irvine.math.z.Z;

/**
 * A096865 Function A062401(x) = phi(sigma(x)) is iterated. Starting with n, a(n) is the smallest term arising in trajectory, either in transient or in terminal cycle.
 * @author Gregory Morse
 */
public class A096865 extends A096859 {

  @Override
  protected Z statistic(final Set<Z> values, final int tail) {
    return Collections.min(values);
  }
}
