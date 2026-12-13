package irvine.oeis.a140;

import irvine.oeis.ExactPrimePredicate;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A140553 Primes p such that neither p - 210 nor p + 210 is prime.
 * @author Gregory Morse
 */
public class A140553 extends FilterSequence {

  /** Construct the sequence. */
  public A140553() {
    super(1, new A000027(), k -> ExactPrimePredicate.is(k)
      && !ExactPrimePredicate.is(k.subtract(210))
      && !ExactPrimePredicate.is(k.add(210)));
  }
}
