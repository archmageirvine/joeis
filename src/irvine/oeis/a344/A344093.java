package irvine.oeis.a344;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A344093 a(n) is the smallest positive integer not already in the sequence such that a(n) + a(n-1) is the product of two distinct primes, with a(1) = 1.
 * @author Gregory Morse
 */
public class A344093 extends GreedyAdjacentSequence {

  /** Construct the sequence. */
  public A344093() {
    super(5);
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    return Functions.OMEGA.i((long) k + last) == 2 && Predicates.SEMIPRIME.is((long) k + last);
  }
}
