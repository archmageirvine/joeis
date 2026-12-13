package irvine.oeis.a245;

import irvine.oeis.ExactPrimePredicate;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;

/**
 * A245305 Numbers k such that 4k+1, 4k+3, and 6k+5 are all primes.
 * @author Gregory Morse
 */
public class A245305 extends FilterSequence {

  /** Construct the sequence. */
  public A245305() {
    super(1, new A001477(), k -> ExactPrimePredicate.is(k.multiply(4).add(1))
      && ExactPrimePredicate.is(k.multiply(4).add(3))
      && ExactPrimePredicate.is(k.multiply(6).add(5)));
  }
}
