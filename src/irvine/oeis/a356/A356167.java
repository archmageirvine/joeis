package irvine.oeis.a356;

import irvine.math.z.Z;
import irvine.oeis.a003.A003961;

/**
 * A356167 Greatest common divisor of A003961(n) and the smallest positive k such that n divides k*A003961(k), where A003961 is fully multiplicative with a(p) = nextprime(p).
 * @author Gregory Morse
 */
public class A356167 extends A356164 {

  private final A003961 mShift = new A003961();


  @Override
  protected Z term(final long n, final long k) {
    return Z.valueOf(k).gcd(mShift.a(n));
  }
}
