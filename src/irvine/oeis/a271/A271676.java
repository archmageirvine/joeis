package irvine.oeis.a271;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A271676 Prime powers k such that 3k + 4 is a perfect square.
 * @author Georg Fischer, Gregory Morse
 */
public class A271676 extends FiniteSequence {

  /** Construct the sequence. */
  public A271676() {
    super(1, FINITE, new Z[0]);
    // (t-2)(t+2) = 3k. For odd k the factors are coprime and one
    // is 1 or 3. For even k, t=2s and (s-1)(s+1) = 3k/4; either
    // s=2 or one factor has 2-adic valuation 1 and is 2 or 6.
    for (int t = 3; t <= 14; ++t) {
      if (t % 3 != 0) {
        final int k = (t * t - 4) / 3;
        if (Predicates.PRIME_POWER.is(k)) {
          add(Z.valueOf(k));
        }
      }
    }
  }
}
