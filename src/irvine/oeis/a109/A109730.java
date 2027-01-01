package irvine.oeis.a109;

import irvine.oeis.a111.A111592;

/**
 * A109730 Lesser of twin admirable numbers: k such that k and k+2 are both admirable numbers.
 * @author Gregory Morse
 */
public class A109730 extends A111592 {

  @Override
  protected boolean accept(final long n, final long sum) {
    final long d = divisor(n, sum);
    return d != 0 && divisor(n + 2, sigma(2)) != 0;
  }
}
