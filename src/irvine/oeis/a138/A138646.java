package irvine.oeis.a138;

import irvine.math.z.Z;
import irvine.oeis.ExactPrimePredicate;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A138646 Primes p such that 5*p-2 is composite.
 * @author Gregory Morse
 */
public class A138646 extends FilterSequence {

  /** Construct the sequence. */
  public A138646() {
    super(1, new A000027(), k -> ExactPrimePredicate.is(k)
      && k.multiply(5).subtract(2).compareTo(Z.ONE) > 0 && !ExactPrimePredicate.is(k.multiply(5).subtract(2)));
  }
}
