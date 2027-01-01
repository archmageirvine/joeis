package irvine.oeis.a350;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.oeis.FilterNumberSequence;

/**
 * A350353 Numbers whose multiset of prime factors has a permutation that is not weakly alternating.
 * @author Gregory Morse
 */
public class A350353 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A350353() {
    super(1, 2, n -> {
      // Three distinct primes allow a monotone triple, and p,q,q,p also works.
      final FactorSequence fs = Jaguar.factor(n);
      return fs.omega() >= 3 || (fs.omega() == 2 && fs.minExponent() >= 2);
    });
  }
}
