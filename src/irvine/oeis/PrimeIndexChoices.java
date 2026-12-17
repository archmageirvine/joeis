package irvine.oeis;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Choices from divisors of the parts of a partition in Heinz order.
 * @author Gregory Morse
 */
public final class PrimeIndexChoices {

  private PrimeIndexChoices() { }

  /** Prime indices with multiplicity, in decreasing order. */
  public static int[] indices(final long n) {
    return HeinzPartitionSequence.partition(n);
  }

  /** Count injections into the initial intervals, starting with the shortest. */
  public static Z intervals(final int[] p) {
    Z count = Z.ONE;
    for (int k = 0; k < p.length; ++k) {
      final int choices = p[p.length - 1 - k] - k;
      if (choices <= 0) {
        return Z.ZERO;
      }
      count = count.multiply(choices);
    }
    return count;
  }

  private static Z[] choices(final int part, final boolean prime) {
    return prime ? Jaguar.factor(part).toZArray() : Jaguar.factor(part).divisors();
  }

  private static Z distinct(final int[] p, final int k, final boolean prime, final Set<Z> used) {
    if (k == 0) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (final Z d : choices(p[k - 1], prime)) {
      if (used.add(d)) {
        sum = sum.add(distinct(p, k - 1, prime, used));
        used.remove(d);
      }
    }
    return sum;
  }

  /** Count choices with no repeated value. */
  public static Z distinct(final int[] p, final boolean prime) {
    return distinct(p, p.length, prime, new HashSet<>());
  }

  // Equal factors at different positions are separate choices, but two
  // selected factors must still have distinct values.
  private static Z positions(final int[] p, final int k, final Set<Integer> used) {
    if (k == 0) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (final int index : indices(p[k - 1])) {
      if (used.add(index)) {
        sum = sum.add(positions(p, k - 1, used));
        used.remove(index);
      }
    }
    return sum;
  }

  /** Count choices of distinct prime indices with multiplicity. */
  public static Z positions(final int[] p) {
    return positions(p, p.length, new HashSet<>());
  }

  /** An unused eligible value can always replace the choice for its part. */
  public static boolean uniqueSet(final int[] p, final boolean prime) {
    final Set<Z> union = new HashSet<>();
    for (final int part : p) {
      Collections.addAll(union, choices(part, prime));
    }
    return union.size() == p.length && !distinct(p, prime).isZero();
  }

  /** Count distinct multisets, forgetting the order of the choices. */
  public static Z multisets(final int[] p, final boolean prime) {
    Set<List<Z>> sets = new HashSet<>();
    sets.add(Collections.emptyList());
    for (final int part : p) {
      final Set<List<Z>> next = new HashSet<>();
      for (final Z d : choices(part, prime)) {
        for (final List<Z> set : sets) {
          final List<Z> list = new ArrayList<>(set);
          list.add(d);
          Collections.sort(list);
          next.add(list);
        }
      }
      sets = next;
    }
    return Z.valueOf(sets.size());
  }

  private static Z ordered(final int[] p, final int k, final Z prev, final boolean prime, final boolean increasing) {
    if (k == 0) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (final Z d : choices(p[k - 1], prime)) {
      if (prev == null || (increasing ? d.compareTo(prev) >= 0 : d.compareTo(prev) <= 0)) {
        sum = sum.add(ordered(p, k - 1, d, prime, increasing));
      }
    }
    return sum;
  }

  /** Count monotone choices from the parts in increasing order. */
  public static Z ordered(final int[] p, final boolean prime, final boolean increasing) {
    return ordered(p, p.length, null, prime, increasing);
  }

  /** Common divisor of the parts. */
  public static int gcd(final int[] p) {
    int gcd = 0;
    for (final int part : p) {
      gcd = Functions.GCD.i(gcd, part);
    }
    return gcd;
  }

  /** Count choices with gcd one by Moebius inversion. */
  public static Z coprime(final int[] p) {
    if (p.length == 0) {
      return Z.ZERO;
    }
    Z sum = Z.ZERO;
    for (final Z d : Jaguar.factor(gcd(p)).divisors()) {
      Z product = Functions.MOBIUS.z(d);
      for (final int part : p) {
        product = product.multiply(Functions.SIGMA0.z(part / d.intValueExact()));
      }
      sum = sum.add(product);
    }
    return sum;
  }
}
