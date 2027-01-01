package irvine.oeis.a354;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A354225 Lexicographically earliest sequence of distinct positive integers such that a(1) = 1 and for any n &gt; 1, n / gcd(n, a(n)) and a(n) / gcd(n, a(n)) are prime.
 * @author Gregory Morse
 */
public class A354225 extends GreedyAdjacentSequence {

  /** Construct the sequence. */
  public A354225() {
    super(3);
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    final int g = Functions.GCD.i(n, k);
    return Predicates.PRIME.is(n / g) && Predicates.PRIME.is(k / g);
  }
}
