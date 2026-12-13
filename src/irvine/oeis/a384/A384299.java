package irvine.oeis.a384;

import irvine.oeis.ExactPrimePredicate;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A384299 Primes p such that p + 8, p + 12 and p + 20 are also primes.
 * @author Gregory Morse
 */
public class A384299 extends FilterSequence {

  /** Construct the sequence. */
  public A384299() {
    super(1, new A000027(), k -> ExactPrimePredicate.is(k)
      && ExactPrimePredicate.is(k.add(8))
      && ExactPrimePredicate.is(k.add(12))
      && ExactPrimePredicate.is(k.add(20)));
  }
}
