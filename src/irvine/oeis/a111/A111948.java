package irvine.oeis.a111;

import irvine.math.function.Functions;

/**
 * A111948 Admirable Harshad numbers n such that the subtracted divisor is equal to the digital sum of n.
 * @author Gregory Morse
 */
public class A111948 extends A111592 {

  @Override
  protected boolean accept(final long n, final long sum) {
    final long d = divisor(n, sum);
    return d != 0 && d == Functions.DIGIT_SUM.l(n);
  }
}
