package irvine.math.matrix;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Unlabeled nonnegative integer matrices with row sum 2 or 3 and enough
 * columns that the number of nonempty columns is unrestricted.
 * @author Gregory Morse
 */
public class StableRowSumMatrices {

  private final boolean mMultiple;
  private final int[] mShift;
  private final boolean mLeafless;
  private final int mK;
  private final int mFactorial;
  private final Map<Integer, List<Z>> mMoments = new HashMap<>();
  private final Map<Integer, List<int[]>> mTerms = new HashMap<>();
  private final Map<String, Z> mCache = new HashMap<>();

  /**
   * Construct the counter.
   * @param k row sum
   */
  public StableRowSumMatrices(final int k) {
    this(k, true, new int[0], false);
  }

  private StableRowSumMatrices(final int k, final boolean multiple, final int[] shift, final boolean leafless) {
    mLeafless = leafless;
    mShift = shift;
    mMultiple = multiple;
    if (k != 2 && k != 3) {
      throw new IllegalArgumentException();
    }
    mK = k;
    mFactorial = Functions.FACTORIAL.i(k);
  }

  /**
   * Count graphs with a specified permutation on distinguished vertices.
   * Each edge is a row of sum two. For a permutation with a fixed points
   * and b fixed points in its square, the number of fixed pairs with
   * repetition is (a^2+b)/2. Excluding loops subtracts a, which amounts
   * to replacing (a,b) by (a-1,b-1) for every permutation power.
   * @param prefix marked vertex cycles
   * @param loops whether to allow loops
   * @param multiple whether to allow repeated edges
   * @return edge counter
   */
  public static StableRowSumMatrices graphs(final int[] prefix, final boolean loops, final boolean multiple) {
    final int[] shift = new int[1 + Math.max(1, Arrays.stream(prefix).max().orElse(0))];
    for (final int d : prefix) {
      shift[d] += d;
    }
    if (!loops) {
      --shift[1];
    }
    return new StableRowSumMatrices(2, multiple, shift, false);
  }

  /**
   * Count unlabeled loopless graphs without vertices of degree one.
   * @param multiple whether to allow multiple edges
   * @return edge counter
   */
  public static StableRowSumMatrices leafless(final boolean multiple) {
    return new StableRowSumMatrices(2, multiple, new int[0], true);
  }

  // In the stable range, mixed cycle count moments are those of independent
  // Poisson variables of mean 1/d. Work with X_d = d times the cycle count.
  private Z moment(final int d, final int e) {
    final List<Z> values = mMoments.computeIfAbsent(d, t -> new ArrayList<>(Collections.singletonList(Z.ONE)));
    while (values.size() <= e) {
      final int n = values.size();
      Z v = d < mShift.length ? values.get(n - 1).multiply(mShift[d]) : Z.ZERO;
      Z b = Z.ONE;
      for (int j = 0; j < n; ++j) {
        v = v.add(values.get(n - 1 - j).multiply(b));
        b = b.multiply((n - 1L - j) * d).divide(j + 1);
      }
      values.add(v);
    }
    return values.get(e);
  }

  // A row fixed by the t-th power is a k-multiset. In the cycle index
  // of S_k replace p_j by Sum_{d | jt} X_d, keeping each monomial only
  // for the least t where it occurs (it then occurs at all multiples).
  private void terms(final List<int[]> list, final int t, final int[] cycles, final int[] term, final int i, final int least) {
    if (i == cycles.length) {
      if (least == t && (mK != 2 || i != 2 || term[0] <= term[1])) {
        list.add(term.clone());
      }
    } else {
      final int j = cycles[i];
      for (int d = 1; d <= j * t; ++d) {
        if ((j * t) % d == 0) {
          term[i] = d + 2;
          terms(list, t, cycles, term, i + 1, Functions.LCM.i(least, d / Functions.GCD.i(d, j)));
        }
      }
    }
  }

  private List<int[]> terms(final int t) {
    final List<int[]> list = new ArrayList<>();
    final int[] ones = new int[mK];
    Arrays.fill(ones, 1);
    terms(list, t, ones, new int[mK], 0, 1);
    for (int j = 1; j < mK; ++j) {
      terms(list, t, new int[]{mK}, new int[1], 0, 1);
    }
    if (mK == 3) {
      for (int j = 0; j < 3; ++j) {
        terms(list, t, new int[]{1, 2}, new int[2], 0, 1);
      }
    }
    return list;
  }

  private boolean needed(final int d, final int t) {
    return d <= t || (d % 2 == 0 && d / 2 <= t) || (mK == 3 && d % 3 == 0 && d / 3 <= t);
  }

  // Let P_t be the sum of terms(t). The row-multiset generating function
  // is Product_t (1-z^t)^(-P_t/(k! t)). Scale [z^n] by n! (k!)^n.
  // For sets instead, use (1+z^t)^(P_t/(k! t)), reversing the sign
  // in the factorial. r counts remaining factors at t.
  private Z solve(final int n, final int t, final int r, final char[] x) {
    if (t == 1 && r == 0) {
      return solve(0, 1, n, x);
    }
    Z factor = Z.ONE;
    int len = 3;
    for (int i = 3; i < x.length; ++i) {
      if (x[i] != 0) {
        final int d = i - 2;
        if (!needed(d, Math.min(t, n)) && (r == 0 || (2 * t % d != 0 && (mK == 2 || 3 * t % d != 0)))) {
          factor = factor.multiply(moment(d, x[i]));
          x[i] = 0;
        } else {
          len = i + 1;
        }
      }
    }
    if (t == 0) {
      return n == 0 ? factor : Z.ZERO;
    }
    // Compact key: three recursion parameters followed by the exponents of X_d.
    x[0] = (char) n;
    x[1] = (char) t;
    x[2] = (char) r;
    final String key = new String(x, 0, len);
    Z v = mCache.get(key);
    if (v == null) {
      if (r != 0) {
        final int length = Math.max(len, mK * t + 3);
        v = r == 1 ? Z.ZERO : solve(n, t, r - 1, Arrays.copyOf(x, length)).multiply((long) mFactorial * t * (mMultiple ? r - 1 : 1 - r));
        if (mLeafless) {
          // Remove loops and multiply by Product_d (1-z^d)^(X_d/d)
          // to exclude endpoints by inclusion-exclusion. For simple graphs
          // expand (1-z^d) as Product_j (1+z^(2^j d))^(-1).
          for (int j = 1; t % j == 0; j *= 2) {
            final char[] y = Arrays.copyOf(x, length);
            ++y[2 + t / j];
            v = v.subtract(solve(n, r == 1 ? Math.min(n, t - 1) : t, r - 1, y).multiply(j == 1 ? 4 : 2 * j));
            if (mMultiple) {
              break;
            }
          }
        }
        for (final int[] term : mTerms.computeIfAbsent(t, this::terms)) {
          final char[] y = Arrays.copyOf(x, length);
          for (final int i : term) {
            ++y[i];
          }
          final Z part = solve(n, r == 1 ? Math.min(n, t - 1) : t, r - 1, y);
          // In the square, the two orders of different factors agree.
          v = v.add(mK == 2 && term.length == 2 && term[0] != term[1] ? part.multiply2() : part);
        }
      } else {
        v = solve(n, t - 1, 0, x.clone());
        Z weight = Z.ONE;
        final Z scale = Z.valueOf(mFactorial).pow(t - 1);
        for (int j = 1; j * t <= n; ++j) {
          weight = weight.multiply(Functions.FACTORIAL.z(n - (j - 1) * t).divide(Functions.FACTORIAL.z(n - j * t))).divide((long) j * t).multiply(scale);
          v = v.add(solve(n - j * t, t, j, x.clone()).multiply(weight));
        }
      }
      if (t <= 4 || (t <= 6 && r > 1) || r == 0) {
        mCache.put(key, v);
      }
    }
    return v.multiply(factor);
  }

  /**
   * Count matrices up to row and column permutations.
   * @param n number of rows
   * @return number of matrices with at least kn columns
   */
  public Z count(final int n) {
    if (n < 0 || n > Character.MAX_VALUE / mK) {
      throw new IllegalArgumentException();
    }
    return solve(n, n, 0, new char[mK * n + 3]).divide(Functions.FACTORIAL.z(n)).divide(Z.valueOf(mFactorial).pow(n));
  }
}
