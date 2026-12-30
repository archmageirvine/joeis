package irvine.oeis.a088;

import irvine.math.z.Z;

/**
 * A088027 Smallest square k such that k-1 is a squarefree number with n prime divisors.
 * @author Sean A. Irvine
 */
public class A088027 extends A088028 {

  @Override
  protected Z select(final Z n) {
    return n;
  }
}
