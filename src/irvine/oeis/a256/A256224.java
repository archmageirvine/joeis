package irvine.oeis.a256;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A256224 a(n) = n if n &lt;= 3, otherwise a(n) is the smallest number not occurring earlier such that gcd(a(n-2), a(n)) is a prime or a power of a prime (but not 1) and gcd(a(n-1), a(n))=1.
 * @author Gregory Morse
 */
public class A256224 extends GreedyAdjacentSequence {

  /** Construct the sequence. */
  public A256224() {
    super(2);
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    return n == 3 || (Functions.GCD.i(k, last) == 1 && Functions.GCD.i(k, older) > 1 && Predicates.PRIME_POWER.is(Functions.GCD.i(k, older)));
  }
}
