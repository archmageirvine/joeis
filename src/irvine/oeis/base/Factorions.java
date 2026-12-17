package irvine.oeis.base;

import java.util.function.IntPredicate;
import java.util.stream.IntStream;

import irvine.math.function.Functions;
import irvine.oeis.FiniteSequence;

/**
 * Positive integers constrained by the sum of the factorials of their digits.
 * @author Gregory Morse
 */
public class Factorions extends FiniteSequence {

  private static final int[] FACTORIAL = IntStream.range(0, 10).map(k -> Functions.FACTORIAL.i(k)).toArray();

  /**
   * Sum the factorials of the decimal digits.
   * @param n number
   * @return digit factorial sum
   */
  protected static int sum(final int n) {
    int s = 0;
    int m = n;
    do {
      s += FACTORIAL[m % 10];
      m /= 10;
    } while (m != 0);
    return s;
  }

  /**
   * Construct the sequence. For eight or more digits, d * 9! + 1 is
   * less than the smallest d-digit number. For cycles apply this
   * argument to their largest member.
   * @param test predicate on the number
   */
  protected Factorions(final IntPredicate test) {
    super(1, FINITE, IntStream.rangeClosed(1, 7 * FACTORIAL[9] + 1).filter(test).toArray());
  }
}
