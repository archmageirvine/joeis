package irvine.oeis.prime;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * Residue classes and first occurrences of short patterns of consecutive prime gaps.
 * @author Gregory Morse
 */
public class PrimeGapPatterns extends FiniteSequence {

  private static final int MODULUS = 2 * 3 * 5 * 7;

  /** Which values to return. */
  protected enum Order {
    /** Patterns in increasing order. */
    PATTERNS,
    /** First primes in pattern order. */
    FIRST,
    /** First primes in increasing order. */
    SORTED
  }

  private static void collect(final Set<Integer> possible, final int n, final int left, final int pattern) {
    if (Functions.GCD.i(n, MODULUS) == 1) {
      if (left == 0) {
        possible.add(pattern);
      } else {
        for (int d = 2; d <= 6; d += 2) {
          collect(possible, n + d, left - 1, 10 * pattern + d);
        }
      }
    }
  }

  private static int pattern(final Fast primes, final long start, final int length) {
    long p = start;
    int code = 0;
    for (int j = 0; j < length; ++j) {
      final long q = primes.nextPrime(p);
      if (q - p > 6) {
        return 0;
      }
      code = 10 * code + (int) (q - p);
      p = q;
    }
    return code;
  }

  private static List<Z> search(final int length, final int gap, final Order order) {
    final Fast primes = new Fast();
    final Set<Integer> possible = new TreeSet<>();
    // Above 7 all primes in a run must be units modulo 210.
    for (int r = 1; r < MODULUS; r += 2) {
      if (length == 1) {
        if (Functions.GCD.i(r * (r + gap), MODULUS) == 1) {
          possible.add(r);
        }
      } else {
        collect(possible, r, length, 0);
      }
    }
    final TreeMap<Integer, Z> first = new TreeMap<>();
    final int start = length == 1 ? 3 : length == 4 ? 5 : 7;
    // Include exceptional small primes, and require a witness for every candidate.
    for (long p = start; p <= 7 || !possible.isEmpty(); p = primes.nextPrime(p)) {
      final int code = pattern(primes, p, length);
      if (code != 0 && (length != 1 || code == gap)) {
        final int key = length == 1 ? (int) (p % MODULUS) : code;
        if (p <= 7 || possible.contains(key)) {
          first.putIfAbsent(key, Z.valueOf(p));
          possible.remove(key);
        }
      }
    }
    if (order == Order.PATTERNS) {
      final List<Z> res = new ArrayList<>();
      for (final int key : first.keySet()) {
        res.add(Z.valueOf(key));
      }
      return res;
    }
    final List<Z> res = new ArrayList<>(first.values());
    if (order == Order.SORTED) {
      Collections.sort(res);
    }
    return res;
  }

  /**
   * Construct the sequence.
   * @param length number of gaps
   * @param gap required gap for pairs, zero for longer patterns
   * @param order output order
   */
  protected PrimeGapPatterns(final int length, final int gap, final Order order) {
    super(1, FINITE, search(length, gap, order));
  }
}
