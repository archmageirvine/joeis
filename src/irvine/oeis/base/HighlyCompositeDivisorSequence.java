package irvine.oeis.base;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * Divisors immediately below or above the square root of highly composite numbers.
 * @author Gregory Morse
 */
public class HighlyCompositeDivisorSequence extends SimpleTransformSequence {
  private static final class PrimePower {
    private final Z mPrime;
    private final int mExponent;

    private PrimePower(final Z prime, final int exponent) {
      mPrime = prime;
      mExponent = exponent;
    }
  }

  /**
   * Construct the transform.
   * @param upper choose the smallest divisor not below the square root if true
   */
  protected HighlyCompositeDivisorSequence(final boolean upper) {
    super(new HighlyCompositeNumbers(), n -> {
      final Z lower = nearRoot(n);
      return upper ? n.divide(lower) : lower;
    });
  }

  private static List<Z> divisors(final List<PrimePower> parts) {
    final List<Z> values = new ArrayList<>();
    values.add(Z.ONE);
    for (final PrimePower factor : parts) {
      final int size = values.size();
      for (int k = 0; k < size; ++k) {
        Z d = values.get(k);
        for (int e = 1; e <= factor.mExponent; ++e) {
          d = d.multiply(factor.mPrime);
          values.add(d);
        }
      }
    }
    return values;
  }

  private static Z bestFactor(final List<Z> choices, final Z limit) {
    int lo = 0;
    int hi = choices.size();
    while (hi - lo > 1) {
      final int mid = lo + (hi - lo) / 2;
      if (choices.get(mid).compareTo(limit) <= 0) {
        lo = mid;
      } else {
        hi = mid;
      }
    }
    return choices.get(lo);
  }

  static Z nearRoot(final Z n) {
    final FactorSequence fs = Jaguar.factor(n);
    final List<PrimePower> factors = new ArrayList<>();
    for (final Z p : fs.toZArray()) {
      factors.add(new PrimePower(p, fs.getExponent(p)));
    }
    factors.sort(Comparator.comparingInt((PrimePower p) -> p.mExponent).reversed());
    final List<PrimePower> left = new ArrayList<>();
    final List<PrimePower> right = new ArrayList<>();
    Z leftSize = Z.ONE;
    Z rightSize = Z.ONE;
    for (final PrimePower factor : factors) {
      if (leftSize.compareTo(rightSize) <= 0) {
        left.add(factor);
        leftSize = leftSize.multiply(factor.mExponent + 1L);
      } else {
        right.add(factor);
        rightSize = rightSize.multiply(factor.mExponent + 1L);
      }
    }
    final Z limit = n.sqrt();
    final List<Z> choices = divisors(right);
    choices.sort(Comparator.naturalOrder());
    Z best = Z.ONE;
    for (final Z d : divisors(left)) {
      if (d.compareTo(limit) <= 0) {
        best = best.max(d.multiply(bestFactor(choices, limit.divide(d))));
        if (best.equals(limit)) {
          break;
        }
      }
    }
    return best;
  }
}
