package irvine.oeis.a255;

import irvine.oeis.ExactPrimePredicate;
import irvine.oeis.FilterSequence;
import irvine.oeis.prime.AffinePrimeArguments;

/**
 * A255218 Numbers k such that 12*k+1, 24*k+1, 36*k+1 and 72*k+1 are all prime.
 * @author Gregory Morse
 */
public class A255218 extends FilterSequence {

  /** Construct the sequence. */
  public A255218() {
    super(1, new AffinePrimeArguments(0, 12, 1, 24, 1, 36, 1, 72, 1), k -> ExactPrimePredicate.is(k.multiply(12).add(1))
      && ExactPrimePredicate.is(k.multiply(24).add(1))
      && ExactPrimePredicate.is(k.multiply(36).add(1))
      && ExactPrimePredicate.is(k.multiply(72).add(1)));
  }
}
