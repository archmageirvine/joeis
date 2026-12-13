package irvine.oeis.a176;

import irvine.math.z.Z;
import irvine.oeis.a115.A115627;

/**
 * A176383 Triangle of the powers of the prime factorization of n! in row n.
 * @author Gregory Morse
 */
public class A176383 extends A115627 {

  @Override
  protected Z term(final long p, final long exponent) {
    return Z.valueOf(p).pow(exponent);
  }
}
