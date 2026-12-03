package irvine.oeis.a356;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * A356172 a(n) = 1 if n is odd and not divisible by two consecutive prime numbers, otherwise 0.
 * @author Gregory Morse
 */
public class A356172 extends A356164 {


  @Override
  protected Z term(final long n, final long k) {
    return Functions.GCD.l(n, k) == 1 ? Z.ONE : Z.ZERO;
  }
}
