package irvine.oeis.a092;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A092105 Primes p such that both p-2 and p-4 are semiprimes.
 * @author Gregory Morse
 */
public class A092105 extends FilterSequence {

  /** Construct the sequence. */
  public A092105() {
    super(1, new A000040(), p -> p.compareTo(Z.FOUR) > 0 && Predicates.SEMIPRIME.is(p.subtract(2)) && Predicates.SEMIPRIME.is(p.subtract(4)));
  }
}
