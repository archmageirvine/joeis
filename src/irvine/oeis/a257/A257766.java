package irvine.oeis.a257;

import java.util.stream.IntStream;

import irvine.math.function.Functions;
import irvine.oeis.FiniteSequence;

/**
 * A257766 Numbers n such that the sum of the digits of n times the square of the sum of the digits squared of n equals n.
 * @author Georg Fischer
 */
public class A257766 extends FiniteSequence {

  /** Construct the sequence. */
  public A257766() {
    // For d digits, n <= 59049d^3, so d <= 8.
    super(1, FINITE, IntStream.rangeClosed(1, 72).flatMap(s -> IntStream.rangeClosed(s, 9 * s).filter(t -> Functions.DIGIT_SUM.i(s * t * t) == s && Functions.DIGIT_SUM_SQUARES.i(s * t * t) == t).map(t -> s * t * t)).sorted().toArray());
  }
}
