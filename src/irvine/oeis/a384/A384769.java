package irvine.oeis.a384;

import irvine.oeis.ExactPrimePredicate;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A384769 Primes p such that p + 6, p + 12, p + 20, p + 26 and p + 32 are also primes.
 * @author Gregory Morse
 */
public class A384769 extends FilterSequence {

  /** Construct the sequence. */
  public A384769() {
    super(1, new A000027(), k -> ExactPrimePredicate.is(k)
      && ExactPrimePredicate.is(k.add(6))
      && ExactPrimePredicate.is(k.add(12))
      && ExactPrimePredicate.is(k.add(20))
      && ExactPrimePredicate.is(k.add(26))
      && ExactPrimePredicate.is(k.add(32)));
  }
}
