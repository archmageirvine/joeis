package irvine.oeis.a140;

import irvine.oeis.ExactPrimePredicate;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A140550 Primes p such that neither p - 26 nor p + 26 is prime.
 * @author Gregory Morse
 */
public class A140550 extends FilterSequence {

  /** Construct the sequence. */
  public A140550() {
    super(1, new A000027(), k -> ExactPrimePredicate.is(k)
      && !ExactPrimePredicate.is(k.subtract(26))
      && !ExactPrimePredicate.is(k.add(26)));
  }
}
