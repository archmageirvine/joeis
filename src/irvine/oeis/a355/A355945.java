package irvine.oeis.a355;

import irvine.math.z.Z;

/**
 * A355945 a(n) = n minus the smallest positive k such that n divides k*A276086(k), where A276086 is primorial base exp-function.
 * @author Gregory Morse
 */
public class A355945 extends A355944 {


  @Override
  protected Z term(final long n, final long k) {
    return Z.valueOf(n - k);
  }
}
