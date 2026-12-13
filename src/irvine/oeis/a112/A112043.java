package irvine.oeis.a112;

import irvine.oeis.ExactPrimePredicate;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;

/**
 * A112043 Numbers k such that 1*k + 1, 3*k + 1, 9*k + 1, 27*k + 1, 81*k + 1, 243*k + 1 are all primes.
 * @author Gregory Morse
 */
public class A112043 extends FilterSequence {

  /** Construct the sequence. */
  public A112043() {
    super(1, new A001477(), k -> ExactPrimePredicate.is(k.add(1))
      && ExactPrimePredicate.is(k.multiply(3).add(1))
      && ExactPrimePredicate.is(k.multiply(9).add(1))
      && ExactPrimePredicate.is(k.multiply(27).add(1))
      && ExactPrimePredicate.is(k.multiply(81).add(1))
      && ExactPrimePredicate.is(k.multiply(243).add(1)));
  }
}
