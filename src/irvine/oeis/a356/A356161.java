package irvine.oeis.a356;

import irvine.math.z.Z;
import irvine.oeis.a355.A355944;

/**
 * A356161 a(n) = 1 if the smallest positive k such that n divides k*A276086(k) is equal to n, otherwise 0, where A276086 is primorial base exp-function.
 * @author Gregory Morse
 */
public class A356161 extends A355944 {


  @Override
  protected Z term(final long n, final long k) {
    return n == k ? Z.ONE : Z.ZERO;
  }
}
