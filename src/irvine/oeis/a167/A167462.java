package irvine.oeis.a167;

import irvine.math.z.Z;
import irvine.oeis.ExactPrimePredicate;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A167462 Primes p such that 2*p-5 is composite.
 * @author Gregory Morse
 */
public class A167462 extends FilterSequence {

  /** Construct the sequence. */
  public A167462() {
    super(1, new A000027(), k -> ExactPrimePredicate.is(k)
      && k.multiply(2).subtract(5).compareTo(Z.ONE) > 0 && !ExactPrimePredicate.is(k.multiply(2).subtract(5)));
  }
}
