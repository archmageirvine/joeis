package irvine.oeis.a385;

import irvine.oeis.ExactPrimePredicate;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A385035 Primes p such that p + 8, p + 14, p + 18 and p + 20 are also primes.
 * @author Gregory Morse
 */
public class A385035 extends FilterSequence {

  /** Construct the sequence. */
  public A385035() {
    super(1, new A000027(), k -> ExactPrimePredicate.is(k)
      && ExactPrimePredicate.is(k.add(8))
      && ExactPrimePredicate.is(k.add(14))
      && ExactPrimePredicate.is(k.add(18))
      && ExactPrimePredicate.is(k.add(20)));
  }
}
