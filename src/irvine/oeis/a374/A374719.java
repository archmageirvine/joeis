package irvine.oeis.a374;

import irvine.oeis.ExactPrimePredicate;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A374719 Primes p such that p + 48 and p + 96 are also prime.
 * @author Gregory Morse
 */
public class A374719 extends FilterSequence {

  /** Construct the sequence. */
  public A374719() {
    super(1, new A000027(), k -> ExactPrimePredicate.is(k)
      && ExactPrimePredicate.is(k.add(48))
      && ExactPrimePredicate.is(k.add(96)));
  }
}
