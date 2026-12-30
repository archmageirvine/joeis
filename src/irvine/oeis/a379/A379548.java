package irvine.oeis.a379;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.recur.LeastUnusedMultipleSequence;

/**
 * A379548 a(1) = 1. For n &gt; 1, a(n) is the earliest novel squarefree number divisible by the smallest prime which does not divide a(n-1).
 * @author Gregory Morse
 */
public class A379548 extends LeastUnusedMultipleSequence {

  @Override
  protected boolean used(final Z n) {
    return super.used(n) || !Predicates.SQUARE_FREE.is(n);
  }

  /** Construct the sequence. */
  public A379548() {
    super(1);
  }

  @Override
  protected Z select(final Z h, final Z i, final Z j) {
    return multiple(firstMissingPrime(j));
  }
}
