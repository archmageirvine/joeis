package irvine.oeis.a125;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A125065 a(1)=1. a(n) is the smallest positive integer not occurring earlier in the sequence such that a(n)/gcd(a(n), a(n-1)) is not a prime.
 * @author Gregory Morse
 */
public class A125065 extends GreedyAdjacentSequence {

  /** Construct the sequence. */
  public A125065() {
    super(4);
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    return !Predicates.PRIME.is(k / Functions.GCD.i(k, last));
  }
}
