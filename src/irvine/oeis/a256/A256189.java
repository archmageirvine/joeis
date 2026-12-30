package irvine.oeis.a256;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A256189 a(n) = n if n &lt;= 3, otherwise a(n) is the smallest number not occurring earlier such that gcd(a(n-2), a(n)) is a prime and gcd(a(n-1), a(n)) = 1.
 * @author Gregory Morse
 */
public class A256189 extends GreedyAdjacentSequence {

  /** Construct the sequence. */
  public A256189() {
    super(2);
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    return n == 3 || (Functions.GCD.i(k, last) == 1 && Predicates.PRIME.is(Functions.GCD.i(k, older)));
  }
}
