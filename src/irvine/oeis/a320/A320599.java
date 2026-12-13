package irvine.oeis.a320;

import irvine.oeis.ExactPrimePredicate;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;

/**
 * A320599 Numbers k such that 4k + 1 and 8k + 1 are both primes.
 * @author Gregory Morse
 */
public class A320599 extends FilterSequence {

  /** Construct the sequence. */
  public A320599() {
    super(1, new A001477(), k -> ExactPrimePredicate.is(k.multiply(4).add(1))
      && ExactPrimePredicate.is(k.multiply(8).add(1)));
  }
}
