package irvine.oeis.a211;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.oeis.FiniteSequence;

/**
 * A211118 One of 17 possible sets of eleven numbers of the form 3^alpha 5^beta 7^gamma whose sum of reciprocals is 1.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A211118 extends FiniteSequence {

  private static boolean smooth(final long n) {
    long v = n;
    for (long p = 3; p <= 7; p += 2) {
      while (v % p == 0) {
        v /= p;
      }
    }
    return v == 1;
  }

  // With k terms left to sum to p/q, the least denominator d satisfies q/p < d <= k*q/p.
  private static void search(final List<long[]> solutions, final long[] terms, final int k, final long min, final long p, final long q) {
    if (k == 1) {
      if (q % p == 0 && q / p >= min && smooth(q / p)) {
        terms[terms.length - 1] = q / p;
        solutions.add(terms.clone());
      }
      return;
    }
    for (long d = Math.max(min, q / p + 1) | 1; d <= k * q / p; d += 2) {
      if (smooth(d)) {
        terms[terms.length - k] = d;
        final long num = p * d - q;
        final long den = q * d;
        final long g = Functions.GCD.l(num, den);
        search(solutions, terms, k - 1, d + 2, num / g, den / g);
      }
    }
  }

  static List<long[]> solutions() {
    final List<long[]> res = new ArrayList<>();
    search(res, new long[11], 11, 3, 1, 1);
    return res;
  }

  /**
   * Select a solution in lexicographic order.
   * @param index zero-based index
   */
  protected A211118(final int index) {
    super(1, FINITE, solutions().get(index));
  }

  /** Construct the sequence. */
  public A211118() {
    this(4);
  }
}
