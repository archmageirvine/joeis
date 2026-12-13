package irvine.oeis.a140;

import irvine.oeis.ExactPrimePredicate;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A140546 Primes p such that neither p - 6 nor p + 6 is prime.
 * @author Gregory Morse
 */
public class A140546 extends FilterSequence {

  /** Construct the sequence. */
  public A140546() {
    super(1, new A000027(), k -> ExactPrimePredicate.is(k)
      && !ExactPrimePredicate.is(k.subtract(6))
      && !ExactPrimePredicate.is(k.add(6)));
  }
}
