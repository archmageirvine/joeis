package irvine.oeis.a060;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.a051.A051912;

/**
 * A060276 a(1) = 2; a(n) = smallest prime &gt; a(n-1) such that the sum of any three nondecreasing terms, chosen from a(1), ..., a(n-1) and a(n), is unique.
 * @author Sean A. Irvine
 */
public class A060276 extends A051912 {

  private final Fast mPrime = new Fast();

  /** Construct the sequence. */
  public A060276() {
    super(1);
  }

  @Override
  protected Z successor(final Z n) {
    return n.signum() < 0 ? Z.TWO : mPrime.nextPrime(n);
  }
}
