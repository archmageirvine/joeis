package irvine.oeis.a173;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001043;

/**
 * A173719 Sums of 2 successive primes s = prime(m) + prime(m+1) such that all digits of s are primes.
 * @author Gregory Morse
 */
public class A173719 extends FilterSequence {

  /** Construct the sequence. */
  public A173719() {
    super(1, new A001043(), s -> {
      for (Z t = s; !t.isZero(); t = t.divide(10)) {
        if (!Predicates.PRIME.is(t.mod(10))) {
          return false;
        }
      }
      return true;
    });
  }
}
