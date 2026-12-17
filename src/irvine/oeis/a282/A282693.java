package irvine.oeis.a282;

import java.util.stream.IntStream;

import irvine.math.function.Functions;
import irvine.oeis.FiniteSequence;

/**
 * A282693 Numbers k such that k = (sum of digits of k)*((sum of digits of k) + 1).
 * @author Georg Fischer
 */
public class A282693 extends FiniteSequence {

  /** Construct the sequence. */
  public A282693() {
    // For d digits, n <= 9d(9d+1), so d <= 4.
    super(1, FINITE, IntStream.rangeClosed(0, 36).filter(s -> Functions.DIGIT_SUM.i(s * (s + 1)) == s).map(s -> s * (s + 1)).toArray());
  }
}
