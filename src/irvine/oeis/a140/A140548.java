package irvine.oeis.a140;

import irvine.oeis.ExactPrimePredicate;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A140548 Primes p such that neither p - 14 nor p + 14 is prime.
 * @author Gregory Morse
 */
public class A140548 extends FilterSequence {

  /** Construct the sequence. */
  public A140548() {
    super(1, new A000027(), k -> ExactPrimePredicate.is(k)
      && !ExactPrimePredicate.is(k.subtract(14))
      && !ExactPrimePredicate.is(k.add(14)));
  }
}
