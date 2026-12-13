package irvine.math.group;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * Identification of finite abelian groups from the orders of distinct elements.
 * @author Gregory Morse
 */
public final class AbelianOrderSamples {

  private AbelianOrderSamples() {
  }

  private static List<List<Integer>> histograms(final int n) {
    final List<List<Integer>> histograms = new ArrayList<>();
    final Z[] divisors = Jaguar.factor(n).divisors();
    for (final List<Z> orders : AbelianGroupTypes.types(Z.valueOf(n))) {
      final List<Integer> hist = new ArrayList<>();
      for (final Z d : divisors) {
        hist.add(UnitGroup.elementsOfOrder(orders, d).intValueExact());
      }
      histograms.add(hist);
    }
    return histograms;
  }

  private static List<Integer> intersection(final List<Integer> a, final List<Integer> b) {
    final List<Integer> result = new ArrayList<>();
    for (int k = 0; k < a.size(); ++k) {
      result.add(Math.min(a.get(k), b.get(k)));
    }
    return result;
  }

  /**
   * Smallest number of distinct sampled elements that always identifies the group.
   * @param n group order
   * @return maximum overlapping histogram size plus one, or zero for a unique group
   */
  public static Z guaranteed(final int n) {
    final List<List<Integer>> histograms = histograms(n);
    int overlap = -1;
    for (int i = 0; i < histograms.size(); ++i) {
      for (int j = 0; j < i; ++j) {
        int count = 0;
        for (final int x : intersection(histograms.get(i), histograms.get(j))) {
          count += x;
        }
        overlap = Math.max(overlap, count);
      }
    }
    return Z.valueOf(overlap + 1L);
  }

  private static Z[] samplePolynomial(final List<Integer> actual, final List<Integer> bound) {
    Z[] polynomial = {Z.ONE};
    for (int i = 0; i < actual.size(); ++i) {
      final int max = bound.get(i);
      if (max > 0) {
        final Z[] next = new Z[polynomial.length + max];
        Arrays.fill(next, Z.ZERO);
        for (int k = 0; k <= max; ++k) {
          final Z choose = Binomial.binomial(actual.get(i), k);
          for (int j = 0; j < polynomial.length; ++j) {
            next[j + k] = next[j + k].add(polynomial[j].multiply(choose));
          }
        }
        polynomial = next;
      }
    }
    return polynomial;
  }

  /**
   * Minimum sample size giving a probability strictly greater than one half
   * of unique identification of a uniformly chosen group, without replacement.
   * @param n group order
   * @return minimum sample size
   */
  public static Z moreThanHalf(final int n) {
    final List<List<Integer>> histograms = histograms(n);
    if (histograms.size() == 1) {
      return Z.ZERO;
    }
    final Z[] identified = new Z[n + 1];
    Arrays.fill(identified, Z.ZERO);
    for (int i = 0; i < histograms.size(); ++i) {
      final List<Integer> actual = histograms.get(i);
      Map<List<Integer>, Z> weights = new HashMap<>();
      weights.put(actual, Z.ONE);
      for (int j = 0; j < histograms.size(); ++j) {
        if (j != i) {
          final Map<List<Integer>, Z> next = new HashMap<>(weights);
          for (final var entry : weights.entrySet()) {
            next.merge(intersection(entry.getKey(), histograms.get(j)), entry.getValue().negate(), Z::add);
          }
          next.values().removeIf(Z::isZero);
          weights = next;
        }
      }
      for (final var entry : weights.entrySet()) {
        final Z[] polynomial = samplePolynomial(actual, entry.getKey());
        for (int k = 0; k < polynomial.length; ++k) {
          identified[k] = identified[k].add(polynomial[k].multiply(entry.getValue()));
        }
      }
    }
    for (int k = 0; k <= n; ++k) {
      if (identified[k].multiply2().compareTo(Binomial.binomial(n, k).multiply(histograms.size())) > 0) {
        return Z.valueOf(k);
      }
    }
    throw new IllegalStateException();
  }
}
