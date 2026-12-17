package irvine.oeis.a270;

import java.util.stream.IntStream;

import irvine.math.function.Functions;
import irvine.oeis.FiniteSequence;

/**
 * A270542 Numbers of the form (pq)^2, where p is the number of digits of n (A055642) and q is the sum of the digits of n (A007953).
 * @author Georg Fischer
 */
public class A270542 extends FiniteSequence {

  /** Construct the sequence. */
  public A270542() {
    // For d digits, n <= 81d^4, so d <= 6.
    super(1, FINITE, IntStream.rangeClosed(0, 9 * 36).map(s -> s * s).filter(n -> Functions.DIGIT_LENGTH.i(n) * Functions.DIGIT_SUM.i(n) == Functions.SQRT.i(n)).toArray());
  }
}
