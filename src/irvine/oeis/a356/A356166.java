package irvine.oeis.a356;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * A356166 Greatest common divisor of n and the smallest positive k such that n divides k*A003961(k), where A003961 is fully multiplicative with a(p) = nextprime(p).
 * @author Gregory Morse
 */
public class A356166 extends A356164 {


  @Override
  protected Z term(final long n, final long k) {
    return Functions.GCD.z(n, k);
  }
}
