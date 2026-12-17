package irvine.oeis.a065;

import java.util.stream.IntStream;

import irvine.math.function.Functions;
import irvine.oeis.FiniteSequence;

/**
 * A065138 Numbers that are equal to the sum of their digits plus the sum of cubes of their digits.
 * @author Georg Fischer
 */
public class A065138 extends FiniteSequence {

  // Each digit contributes at most 738, so no solution has more than 4 digits.
  /** Construct the sequence. */
  public A065138() {
    super(1, FINITE, IntStream.rangeClosed(0, 4 * 738).filter(n -> Functions.DIGIT_SUM.i(n) + Functions.DIGIT_SUM_CUBES.i(n) == n).toArray());
  }
}
