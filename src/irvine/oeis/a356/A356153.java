package irvine.oeis.a356;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a355.A355944;

/**
 * A356153 Denominator of n / the smallest positive k such that n divides k*A276086(k), where A276086 is primorial base exp-function.
 * @author Gregory Morse
 */
public class A356153 extends A355944 {


  @Override
  protected Z term(final long n, final long k) {
    return Z.valueOf(k / Functions.GCD.l(n, k));
  }
}
