package irvine.oeis.a284;

import irvine.math.predicate.Predicates;
import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A284047 a(n) is the smallest positive integer not already in the sequence such that a(n) + a(n-1) and a(n)^2 + a(n-1)^2 are primes, with a(1) = 1.
 * @author Gregory Morse
 */
public class A284047 extends GreedyAdjacentSequence {

  /** Construct the sequence. */
  public A284047() {
    super(2);
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    return Predicates.PRIME.is((long) k + last) && Predicates.PRIME.is((long) k * k + (long) last * last);
  }
}
