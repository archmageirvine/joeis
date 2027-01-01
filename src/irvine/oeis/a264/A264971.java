package irvine.oeis.a264;

import irvine.math.z.Z;

/**
 * A264971 If A262686(n) = 0, a(n) = 1, otherwise a(n) = 1 + a(A262686(n)), where A262686(n) = largest number k such that k - d(k) = n, or 0 if no such number exists, and d(n) = the number of divisors of n (A000005).
 * @author Gregory Morse
 */
public class A264971 extends A264970 {

  @Override
  public Z next() {
    return super.next().add(1);
  }
}
