package irvine.oeis.a354;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A354224 Lexicographically earliest sequence of distinct positive integers such that a(1) = 1 and for any n &gt; 1, the greatest common divisor of n and a(n) is a prime number.
 * @author Gregory Morse
 */
public class A354224 extends GreedyAdjacentSequence {

  /** Construct the sequence. */
  public A354224() {
    super(2);
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    return Predicates.PRIME.is(Functions.GCD.i(n, k));
  }
}
