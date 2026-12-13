package irvine.oeis.a281;

import irvine.oeis.ExactPrimePredicate;
import irvine.oeis.FilterSequence;
import irvine.oeis.prime.AffinePrimeArguments;

/**
 * A281937 Numbers k such that k - 13, k + 1, k + 5, k + 7, and k + 13 are all prime.
 * @author Gregory Morse
 */
public class A281937 extends FilterSequence {

  /** Construct the sequence. */
  public A281937() {
    super(1, new AffinePrimeArguments(0, 1, -13, 1, 1, 1, 5, 1, 7, 1, 13), k -> ExactPrimePredicate.is(k.subtract(13))
      && ExactPrimePredicate.is(k.add(1))
      && ExactPrimePredicate.is(k.add(5))
      && ExactPrimePredicate.is(k.add(7))
      && ExactPrimePredicate.is(k.add(13)));
  }
}
