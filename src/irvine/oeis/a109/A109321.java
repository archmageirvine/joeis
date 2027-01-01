package irvine.oeis.a109;

import irvine.oeis.a111.A111592;

/**
 * A109321 Admirable numbers n such that the subtracted divisor is &gt; sqrt(n).
 * @author Gregory Morse
 */
public class A109321 extends A111592 {

  @Override
  protected boolean accept(final long n, final long sum) {
    final long d = divisor(n, sum);
    return d != 0 && d > n / d;
  }
}
