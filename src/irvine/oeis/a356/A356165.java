package irvine.oeis.a356;

import irvine.math.z.Z;

/**
 * A356165 a(n) = n minus the smallest positive k such that n divides k*A003961(k), where A003961 is fully multiplicative with a(p) = nextprime(p).
 * @author Gregory Morse
 */
public class A356165 extends A356164 {


  @Override
  protected Z term(final long n, final long k) {
    return Z.valueOf(n - k);
  }
}
