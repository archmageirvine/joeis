package irvine.oeis.a388;

import irvine.math.function.Functions;

/**
 * A388652 a(1) = 1, a(2) = 2; for n &gt; 2, a(n) is the smallest unused positive number that shares a factor with a(n-1) and has at least one prime exponent in its prime factorization that equals a prime exponent in the prime factorization of a(n-1).
 * @author Gregory Morse
 */
public class A388652 extends A388651 {

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    return Functions.GCD.i(last, k) > 1 && super.accept(n, older, last, k);
  }
}
