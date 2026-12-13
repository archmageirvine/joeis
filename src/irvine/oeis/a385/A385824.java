package irvine.oeis.a385;

import irvine.oeis.ExactPrimePredicate;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A385824 Primes p such that p + 10, p + 18, p + 24, p + 28 and p + 30 are also primes.
 * @author Gregory Morse
 */
public class A385824 extends FilterSequence {

  /** Construct the sequence. */
  public A385824() {
    super(1, new A000027(), k -> ExactPrimePredicate.is(k)
      && ExactPrimePredicate.is(k.add(10))
      && ExactPrimePredicate.is(k.add(18))
      && ExactPrimePredicate.is(k.add(24))
      && ExactPrimePredicate.is(k.add(28))
      && ExactPrimePredicate.is(k.add(30)));
  }
}
