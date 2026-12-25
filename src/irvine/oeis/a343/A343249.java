package irvine.oeis.a343;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A343249 a(n) is the least k0 &lt;= n such that v_2(n), the 2-adic order of n, can be obtained by the formula: v_2(n) = log_2(n / L_2(k0, n)), where L_2(k0, n) is the lowest common denominator of the elements of the set S_2(k0, n) = {(1/n)*binomial(n, k), with 0 &lt; k &lt;= k0 such that k is not divisible by 2} or 0 if no such k0 exists.
 * @author Gregory Morse
 */
public class A343249 extends LambdaSequence {

  /** Construct the sequence. */
  public A343249() {
    this(2);
  }

  /**
   * Construct the threshold for a given prime.
   * @param prime the prime excluded from the indices k
   */
  protected A343249(final long prime) {
    super(1, n -> {
      final FactorSequence factorization = Jaguar.factor(n);
      Z max = Z.ONE;
      // By Lucas's theorem, the first positive k with binomial(n,k) nonzero
      // modulo q is q^ord_q(n). It is permitted whenever q differs from prime.
      for (final Z q : factorization.toZArray()) {
        if (!q.equals(Z.valueOf(prime))) {
          max = max.max(q.pow(factorization.getExponent(q)));
        }
      }
      return max;
    });
  }
}
