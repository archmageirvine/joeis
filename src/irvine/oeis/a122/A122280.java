package irvine.oeis.a122;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A122280 a(1) = 1, a(2) = 2; for n &gt;= 3, a(n) = the smallest positive integer not occurring earlier in the sequence such that gcd(a(n-1), a(n)) is a prime.
 * @author Gregory Morse
 */
public class A122280 extends GreedyAdjacentSequence {

  /** Construct the sequence. */
  public A122280() {
    super(2);
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    return Predicates.PRIME.is(Functions.GCD.i(last, k));
  }
}
