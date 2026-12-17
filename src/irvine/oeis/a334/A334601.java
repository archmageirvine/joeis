package irvine.oeis.a334;

import java.util.stream.IntStream;

import irvine.math.function.Functions;
import irvine.oeis.FiniteSequence;

/**
 * A334601 Positive integers m such that sum of cubes of the digits of m, t=A055012(m), is a multiple of m (m/A055012(m) is an integer &gt;= 1).
 * @author Georg Fischer
 */
public class A334601 extends FiniteSequence {

  // Each digit contributes at most 729, so no solution has more than 4 digits.
  /** Construct the sequence. */
  public A334601() {
    super(1, FINITE, IntStream.rangeClosed(1, 4 * 729).filter(n -> Functions.DIGIT_SUM_CUBES.i(n) % n == 0).toArray());
  }
}
