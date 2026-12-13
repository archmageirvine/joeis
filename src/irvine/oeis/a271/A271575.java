package irvine.oeis.a271;

import irvine.oeis.ExactPrimePredicate;
import irvine.oeis.FilterSequence;
import irvine.oeis.prime.AffinePrimeArguments;

/**
 * A271575
 * @author Gregory Morse
 */
public class A271575 extends FilterSequence {

  /** Construct the sequence. */
  public A271575() {
    super(1, new AffinePrimeArguments(1, 1, 0, 1, 10, 1, 100, 1, 1000), k -> ExactPrimePredicate.is(k)
      && ExactPrimePredicate.is(k.add(10))
      && ExactPrimePredicate.is(k.add(100))
      && ExactPrimePredicate.is(k.add(1000)));
  }
}
