package irvine.oeis.a064;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A064374 Numbers k such that sigma(k) &gt; phi(k)^2.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A064374 extends FiniteSequence {

  /**
   * Construct the sequence.
   * @param k exponent from 1 to 4
   */
  protected A064374(final int k) {
    super(1, FINITE, new Z[0]);
    // sigma_k(n)/n^k <= n/phi(n), so n < (n/phi(n))^(k+2).
    // For six distinct primes this already fails at the primorial
    // 30030 > (30030/5760)^6, and the next prime grows the left
    // side faster. Hence n/phi(n) <= 2310/480 (five primes).
    final int limit = Z.valueOf(2310).pow(k + 2).divide(Z.valueOf(480).pow(k + 2)).intValueExact();
    for (int n = 2; n <= limit; ++n) {
      final FactorSequence fs = Jaguar.factor(n);
      if (fs.sigma(k).compareTo(fs.phi().pow(k + 1)) > 0) {
        add(Z.valueOf(n));
      }
    }
  }

  /** Construct the sequence. */
  public A064374() {
    this(1);
  }
}
