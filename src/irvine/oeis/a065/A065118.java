package irvine.oeis.a065;

import java.util.stream.IntStream;

import irvine.math.function.Functions;
import irvine.oeis.FiniteSequence;

/**
 * A065118 Numbers which are 19 times the sum of their digits.
 * @author Georg Fischer
 */
public class A065118 extends FiniteSequence {

  /** Construct the sequence. */
  public A065118() {
    // n <= 171d for d digits, so d <= 3.
    super(0, FINITE, IntStream.rangeClosed(1, 27).map(s -> 19 * s).filter(n -> Functions.DIGIT_SUM.i(n) * 19 == n).toArray());
  }
}
