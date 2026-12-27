package irvine.oeis.a046;

import java.util.Arrays;
import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A046043 Autobiographical numbers (or curious numbers): list of numbers m = x_0 x_1 x_2 ... x_{b-1} (written in base b) such that x_i is the number of "digits" in m that are equal to i, for all i=0,...,b-1.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A046043 extends FiniteSequence {

  private static boolean match(final int[] a, final int[] b) {
    final int[] counts = new int[a.length];
    for (final int d : b) {
      if (d >= counts.length) {
        return false;
      }
      ++counts[d];
    }
    return b[0] != 0 && Arrays.equals(a, counts) && !Arrays.equals(a, b);
  }

  private static void search(final TreeSet<Z> solutions, final int[] a, final int size, final boolean pair, final int k, final int left) {
    if (k == a.length) {
      if (left == 0) {
        final int[] counts = new int[size];
        long n = 0;
        for (final int d : a) {
          ++counts[d];
          n = 10 * n + d;
        }
        if (pair ? match(a, counts) : Arrays.equals(a, counts)) {
          solutions.add(Z.valueOf(n));
        }
      }
      return;
    }
    for (int d = k == 0 ? 1 : 0; d < size && d <= 9 && d <= left; ++d) {
      a[k] = d;
      search(solutions, a, size, pair, k + 1, left - d);
    }
  }

  protected A046043(final int limit, final boolean pair) {
    super(1, FINITE, new Z[0]);
    final TreeSet<Z> solutions = new TreeSet<>();
    for (int len = 1; len <= limit; ++len) {
      final int[] a = new int[len];
      // The sum of the digits equals the length of the number being described.
      for (int size = pair ? 1 : len; size <= (pair ? limit : len); ++size) {
        search(solutions, a, size, pair, 0, size);
      }
    }
    for (final Z n : solutions) {
      add(n);
    }
  }

  /** Construct the sequence. */
  public A046043() {
    this(10, false);
  }
}
