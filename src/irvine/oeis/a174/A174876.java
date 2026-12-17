package irvine.oeis.a174;

import java.util.stream.IntStream;

import irvine.math.function.Functions;
import irvine.oeis.FiniteSequence;

/**
 * A174876 Numbers k such that the sum of squares of their digits &gt; k.
 * @author Georg Fischer
 */
public class A174876 extends FiniteSequence {

  // Each digit contributes at most 81, so no solution has more than 3 digits.
  /** Construct the sequence. */
  public A174876() {
    super(1, FINITE, IntStream.rangeClosed(1, 3 * 81).filter(n -> Functions.DIGIT_SUM_SQUARES.i(n) > n).toArray());
  }
}
