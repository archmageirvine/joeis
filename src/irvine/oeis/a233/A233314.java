package irvine.oeis.a233;

import irvine.math.z.Z;
import irvine.oeis.ExactPrimePredicate;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A233314 Primes p such that p+6 and p+12 are composite.
 * @author Gregory Morse
 */
public class A233314 extends FilterSequence {

  /** Construct the sequence. */
  public A233314() {
    super(1, new A000027(), k -> ExactPrimePredicate.is(k)
      && k.add(6).compareTo(Z.ONE) > 0 && !ExactPrimePredicate.is(k.add(6))
      && k.add(12).compareTo(Z.ONE) > 0 && !ExactPrimePredicate.is(k.add(12)));
  }
}
