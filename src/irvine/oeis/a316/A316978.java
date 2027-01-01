package irvine.oeis.a316;

import java.util.HashSet;
import java.util.List;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.partition.FactorizationProfile;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A316978 Number of factorizations of n into factors &gt; 1 with no equivalent primes.
 * @author Gregory Morse
 */
public class A316978 extends LambdaSequence {

  private static boolean accept(final List<Z> f, final Z[] primes, final boolean distinct, final boolean antichain, final boolean strict) {
    if (distinct && new HashSet<>(f).size() != f.size()) {
      return false;
    }
    final FactorSequence[] factors = f.stream().map(Jaguar::factor).toArray(FactorSequence[]::new);
    for (int i = 0; i < primes.length; ++i) {
      for (int j = 0; j < i; ++j) {
        boolean less = false;
        boolean more = false;
        for (final FactorSequence fs : factors) {
          final int a = fs.getExponent(primes[i]);
          final int b = fs.getExponent(primes[j]);
          less |= a < b;
          more |= a > b;
        }
        if ((strict && !less && !more) || (antichain && less != more)) {
          return false;
        }
      }
    }
    return true;
  }

  /**
   * Construct the sequence.
   * @param distinct require distinct factors
   * @param antichain forbid proper containment of prime multiplicity vectors
   * @param strict forbid equal vectors
   */
  protected A316978(final boolean distinct, final boolean antichain, final boolean strict) {
    super(1, n -> {
      final Z[] primes = Jaguar.factor(n).toZArray();
      return FactorizationProfile.sum(Z.valueOf(n), f -> accept(f, primes, distinct, antichain, strict) ? Z.ONE : Z.ZERO);
    });
  }

  /** Construct the sequence. */
  public A316978() {
    this(false, false, true);
  }
}
