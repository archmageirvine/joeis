package irvine.oeis.a270;

import java.util.stream.IntStream;

import irvine.math.function.Functions;
import irvine.oeis.FiniteSequence;

/**
 * A270537 Numbers that are equal to their number of digits multiplied by the sum the cubes of the digits.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A270537 extends FiniteSequence {

  /** Construct the sequence. */
  public A270537() {
    // For n >= 6 digits, 729*n^2 < 10^(n-1).
    super(1, FINITE, IntStream.range(1, 100000)
      .filter(k -> k == Functions.DIGIT_LENGTH.l(k) * Functions.DIGIT_SUM_CUBES.l(k)).toArray());
  }
}
