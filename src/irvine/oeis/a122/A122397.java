package irvine.oeis.a122;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A122397 a(1)=1, a(2)=2, a(3)=3; for n &gt;= 4, a(n) is the smallest positive integer not occurring earlier in the sequence such that gcd(a(n-2), a(n)) is a prime.
 * @author Gregory Morse
 */
public class A122397 extends GreedyAdjacentSequence {

  /** Construct the sequence. */
  public A122397() {
    super(2);
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    return n == 3 || Predicates.PRIME.is(Functions.GCD.i(older, k));
  }
}
