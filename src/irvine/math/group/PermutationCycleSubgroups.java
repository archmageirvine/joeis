package irvine.math.group;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;

/**
 * Cyclic subgroups of symmetric and alternating groups by cycle type.
 * @author Gregory Morse
 */
public final class PermutationCycleSubgroups {

  private PermutationCycleSubgroups() {
  }

  private static boolean extendsToLarger(final int[] multiplicities, final int max,
                                          final Z order, final List<Integer> primes,
                                          final boolean alternating) {
    for (final int p : primes) {
      final boolean divides = order.mod(p) == 0;
      if (!divides && p > max && !(alternating && p == 2)) {
        continue;
      }
      int merges = 0;
      boolean possible = true;
      for (int k = p; k < multiplicities.length; k += p) {
        if (multiplicities[k] % p != 0) {
          possible = false;
          break;
        }
        merges += multiplicities[k] / p;
      }
      if (!possible) {
        continue;
      }
      if (p != 2 || !alternating) {
        if (divides || max >= p) {
          return true;
        }
      } else {
        // A square root is even exactly when the number of merged pairs is even.
        int optional = 0;
        for (int k = 1; k < multiplicities.length; k += 2) {
          optional += multiplicities[k] / 2;
        }
        final int firstEven = merges == 0 ? 2 : merges + (merges & 1);
        if (firstEven <= merges + optional) {
          return true;
        }
      }
    }
    return false;
  }

  private static boolean splits(final int[] parts, final int[] multiplicities) {
    Z product = Z.ONE;
    for (final int k : parts) {
      if ((k & 1) == 0 || multiplicities[k] > 1) {
        return false;
      }
      product = product.multiply(k);
    }
    // With distinct odd cycle sizes, the sign of a simultaneous power
    // multiplier is the Jacobi symbol with denominator their product.
    return product.isSquare();
  }

  private static Z centralizerSize(final int[] multiplicities, final Z[] factorial) {
    Z size = Z.ONE;
    for (int k = 1; k < multiplicities.length; ++k) {
      final int c = multiplicities[k];
      if (c != 0) {
        size = size.multiply(Z.valueOf(k).pow(c)).multiply(factorial[c]);
      }
    }
    return size;
  }

  /**
   * Count classes or labelled cyclic subgroups, separately by their order.
   * @param n permutation degree
   * @param alternating restrict to even permutations
   * @param maximal restrict to maximal cyclic subgroups
   * @param classes count conjugacy classes rather than individual subgroups
   * @return counts by order
   */
  public static TreeMap<Z, Z> counts(final int n, final boolean alternating,
                                      final boolean maximal, final boolean classes) {
    final TreeMap<Z, Z> result = new TreeMap<>();
    final Map<Z, Z> totients = new HashMap<>();
    final List<Integer> primes = new ArrayList<>();
    final Fast prime = new Fast();
    for (long p = 2; p <= n; p = prime.nextPrime(p)) {
      primes.add((int) p);
    }
    final Z[] factorial = new Z[n + 1];
    factorial[0] = Z.ONE;
    for (int k = 1; k <= n; ++k) {
      factorial[k] = factorial[k - 1].multiply(k);
    }
    final IntegerPartition partitions = new IntegerPartition(n);
    int[] parts;
    while ((parts = partitions.next()) != null) {
      if (alternating && ((n - parts.length) & 1) != 0) {
        continue;
      }
      final int[] multiplicities = new int[n + 1];
      Z order = Z.ONE;
      int max = 0;
      for (final int k : parts) {
        max = Math.max(max, ++multiplicities[k]);
        if (multiplicities[k] == 1) {
          order = order.lcm(k);
        }
      }
      if (!maximal || !extendsToLarger(multiplicities, max, order, primes, alternating)) {
        final Z value;
        if (classes) {
          value = alternating && n >= 2 && splits(parts, multiplicities) ? Z.TWO : Z.ONE;
        } else {
          value = factorial[n].divide(centralizerSize(multiplicities, factorial)
            .multiply(totients.computeIfAbsent(order, Functions.PHI::z)));
        }
        result.merge(order, value, Z::add);
      }
    }
    return result;
  }
}
