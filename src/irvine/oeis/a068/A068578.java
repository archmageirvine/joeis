package irvine.oeis.a068;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A068578 Numbers k such that tau(k)*sigma(k) &gt; k*phi(k).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A068578 extends FiniteSequence {

  /** Construct the sequence. */
  public A068578() {
    super(1, FINITE, new Z[0]);
    // The local factor tau(p^e)*sigma(p^e)/(p^e*phi(p^e)) decreases
    // with e and p; its product at 2*3*5*7 is below 1. Hence at most
    // three primes, and sqrt(n) < 2*(n/phi(n))^2 <= 2*(30/8)^2.
    for (int k = 2; k < 792; ++k) {
      final FactorSequence fs = Jaguar.factor(k);
      if (fs.tau().multiply(fs.sigma()).compareTo(fs.phi().multiply(k)) > 0) {
        add(Z.valueOf(k));
      }
    }
  }
}
