package irvine.oeis.a367;

import java.util.HashMap;
import java.util.Map;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A367580 Multiset multiplicity kernel (MMK) of n. Product of (least prime factor with exponent k)^(number of prime factors with exponent k) over all distinct exponents k appearing in the prime factorization of n.
 * @author Gregory Morse
 */
public class A367580 extends LambdaSequence {

  private static Z kernel(final long n, final boolean largest) {
    final FactorSequence fs = Jaguar.factor(n);
    final Map<Integer, Integer> counts = new HashMap<>();
    final Map<Integer, Z> extremes = new HashMap<>();
    for (final Z p : fs.toZArray()) {
      final int e = fs.getExponent(p);
      counts.merge(e, 1, Integer::sum);
      extremes.merge(e, p, largest ? Z::max : Z::min);
    }
    Z prod = Z.ONE;
    for (final Map.Entry<Integer, Z> e : extremes.entrySet()) {
      prod = prod.multiply(e.getValue().pow(counts.get(e.getKey())));
    }
    return prod;
  }

  /** Construct the sequence. */
  public A367580() {
    this(false);
  }

  /**
   * Choose a multiplicity representative.
   * @param largest whether to use the largest instead of the smallest prime
   */
  protected A367580(final boolean largest) {
    super(1, n -> kernel(n, largest));
  }
}
