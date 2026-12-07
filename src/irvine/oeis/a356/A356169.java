package irvine.oeis.a356;

import irvine.math.z.Z;
import irvine.oeis.a003.A003961;

/**
 * A356169 a(n) = n - gcd(n, A003961(A356164(n))), where A356164(n) is the smallest positive k such that n divides k*A003961(k), and A003961 is fully multiplicative with a(p) = nextprime(p).
 * @author Gregory Morse
 */
public class A356169 extends A356164 {

  private final A003961 mShift = new A003961();


  @Override
  protected Z term(final long n, final long k) {
    return Z.valueOf(n).subtract(Z.valueOf(n).gcd(mShift.a(k)));
  }
}
