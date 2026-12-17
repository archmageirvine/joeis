package irvine.oeis.a357;

import java.util.stream.IntStream;

import irvine.math.function.Functions;
import irvine.oeis.FiniteSequence;

/**
 * A357080 Numbers k such that the sum of the digits of k multiplied by the sum of the digits of k^2 equals k.
 * @author Georg Fischer
 */
public class A357080 extends FiniteSequence {

  /** Construct the sequence. */
  public A357080() {
    // For d digits, n <= 162d^2, so d <= 4.
    super(1, FINITE, IntStream.rangeClosed(0, 162 * 16).filter(n -> Functions.DIGIT_SUM.i(n) * Functions.DIGIT_SUM.i(n * n) == n).toArray());
  }
}
