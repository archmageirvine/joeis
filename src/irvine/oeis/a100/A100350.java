package irvine.oeis.a100;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A100350 Primes p such that p-2^k is a prime or semiprime for all k &gt; 0 with 2^k &lt; p.
 * @author Gregory Morse
 */
public class A100350 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A100350() {
    super(1, p -> {
      if (p.isEven()) {
        return false;
      }
      for (int j = 1; j < p.bitLength(); ++j) {
        final Z d = p.subtract(Z.ONE.shiftLeft(j));
        if (!d.isProbablePrime() && !Predicates.SEMIPRIME.is(d)) {
          return false;
        }
      }
      return true;
    });
  }
}
