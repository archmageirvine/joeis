package irvine.oeis.a201;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A201543 a(n) is the smallest positive integer not in {a(1), ..., a(n - 1)} such that the sum of the least significant digit of a(n) and the most significant digit of a(n - 1) is a prime, with a(1) = 1.
 * @author Gregory Morse
 */
public class A201543 extends GreedyAdjacentSequence {

  /** Construct the sequence. */
  public A201543() {
    super(2);
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    return Predicates.PRIME.is(Functions.LEADING_DIGIT.i(last) + k % 10);
  }
}
