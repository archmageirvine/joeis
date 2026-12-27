package irvine.oeis.a288;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A288350 Lexically smallest string of n digits from 1...9, such that no formula using the single digits in the given order exists that evaluates to 0.
 * @author Georg Fischer, Gregory Morse
 */
public class A288350 extends FiniteSequence {

  private static boolean possible(final Map<String, Set<Long>> values, final String s) {
    // All proper substrings must fail to reach zero, or multiplication suffices.
    // For addition and subtraction, compare absolute values at each split.
    for (int k = 1; k < s.length(); ++k) {
      final Set<Long> left = values.get(s.substring(0, k));
      final Set<Long> right = values.get(s.substring(k));
      if (left == null || right == null || !Collections.disjoint(left, right)) {
        return true;
      }
    }
    return false;
  }

  // Store reduced fractions as a pair of ints. The sum of numerator and
  // denominator is at most the product of (digit + 1), hence at most 10^7.
  private static long key(final int n, final int d) {
    final int g = Functions.GCD.i(n, d);
    return ((long) (n / g) << 32) | (d / g);
  }

  private static Set<Long> expressions(final Map<String, Set<Long>> values, final String s) {
    final Set<Long> results = new HashSet<>();
    for (int k = 1; k < s.length(); ++k) {
      for (final long a : values.get(s.substring(0, k))) {
        for (final long b : values.get(s.substring(k))) {
          final int u = (int) (a >>> 32);
          final int v = (int) a;
          final int x = (int) (b >>> 32);
          final int y = (int) b;
          results.add(key(u * y + v * x, v * y));
          results.add(key(Math.abs(u * y - v * x), v * y));
          results.add(key(u * x, v * y));
          results.add(key(u * y, v * x));
        }
      }
    }
    return results;
  }

  static List<Set<String>> rows(final int limit) {
    final Map<String, Set<Long>> values = new TreeMap<>();
    Set<String> row = new TreeSet<>();
    for (int d = 1; d <= 9; ++d) {
      final String s = Integer.toString(d);
      row.add(s);
      values.put(s, Collections.singleton(key(d, 1)));
    }
    final List<Set<String>> rows = new ArrayList<>();
    while (!row.isEmpty()) {
      rows.add(row);
      if (rows.size() == limit) {
        break;
      }
      final Set<String> next = new TreeSet<>();
      for (final String prefix : row) {
        for (int d = 1; d <= 9; ++d) {
          final String s = prefix + d;
          if (row.contains(s.substring(1)) && !possible(values, s)) {
            next.add(s);
          }
        }
      }
      if (rows.size() + 1 < limit) {
        for (final String s : next) {
          values.put(s, expressions(values, s));
        }
      }
      row = next;
    }
    return rows;
  }

  /** Construct the sequence. */
  public A288350() {
    super(1, FINITE, new Z[0]);
    for (final Set<String> row : rows(8)) {
      add(new Z(row.iterator().next()));
    }
  }
}
