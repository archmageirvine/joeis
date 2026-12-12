
package irvine.oeis.a402;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A402575 Maximum cycle length of a XOR-of-self-and-edge-neighbors cellular automaton on a triangular grid of n^2 triangular cells, starting from a single activated cell.
  * @author Sean A. Irvine
 */
public class A402575 extends Sequence1 {

  // After Roman Khrabrov

  private int mN = 0;

  private static int size(final int n) {
    return n * n;
  }

  private static int stride(final int n) {
    return (n * n + 63) / 64;
  }

  private static long bit(final int i) {
    return 1L << (i & 63);
  }

  private static boolean get(final long[] a, final int i) {
    return (a[i >>> 6] & bit(i)) != 0;
  }

  private static void set(final long[] a, final int i) {
    a[i >>> 6] |= bit(i);
  }

  private static int row(final int index) {
    return Functions.SQRT.i(index);
  }

  /*
   * Construct the transition matrix for a triangular board.
   * Each set bit in ruleBits specifies a cell in the local rule.
   */
  private static long[][] createMatrix(final int width, final int ruleBits, final int ruleWidth) {
    final int matrixSize = size(width);
    final int s = stride(width);
    final long[][] result = new long[matrixSize][s];

    if (ruleWidth % 3 != 2) {
      throw new IllegalArgumentException();
    }

    final int center = (ruleWidth - 2) / 3;
    final int ruleSize = ruleWidth * ruleWidth;
    for (int i = 0; i < matrixSize; ++i) {
      final int triangleRow = row(i);
      final int triangleRowIndex = i - triangleRow * triangleRow;
      final int cellP = triangleRow - (triangleRowIndex + 1) / 2;
      final int cellQ = width - triangleRow - 1;
      final int cellR = triangleRowIndex / 2;
      final boolean upsideDown = cellP + cellQ + cellR == width - 2;
      for (int j = 0; j < ruleSize; ++j) {
        if ((ruleBits & (1 << j)) == 0) {
          continue;
        }
        final int ruleRow = row(j);
        final int ruleRowIndex = j - ruleRow * ruleRow;
        final int ruleP = ruleRow - (ruleRowIndex + 1) / 2;
        final int ruleQ = ruleWidth - ruleRow - 1;
        final int ruleR = ruleRowIndex / 2;
        final int offsetP = upsideDown ? ruleP - center : center - ruleP;
        final int offsetQ = upsideDown ? ruleQ - center : center - ruleQ;
        final int offsetR = upsideDown ? ruleR - center : center - ruleR;
        final int p = cellP + offsetP;
        final int q = cellQ + offsetQ;
        final int r = cellR + offsetR;
        if (p >= 0 && p < width && q >= 0 && q < width && r >= 0 && r < width) {
          final int m = width - q - 1;
          final int col = r + m * (m + 1) - p;
          result[i][col >>> 6] ^= bit(col);
        }
      }
    }
    return result;
  }

  private static long[][] transpose(final long[][] a, final int n) {
    final int s = stride(n);
    final long[][] result = new long[n * n][s];
    for (int i = 0; i < n * n; ++i) {
      for (int j = 0; j < n * n; ++j) {
        if (get(a[i], j)) {
          set(result[j], i);
        }
      }
    }
    return result;
  }

  /*
   * Matrix multiplication over GF(2).
   */
  private static long[][] multiply(final long[][] a, final long[][] b, final int n) {
    final int matrixSize = n * n;
    final int s = stride(n);
    final long[][] bt = transpose(b, n);
    final long[][] result = new long[matrixSize][s];

    for (int i = 0; i < matrixSize; ++i) {
      for (int j = 0; j < matrixSize; ++j) {
        int parity = 0;
        for (int k = 0; k < s; ++k) {
          parity ^= Long.bitCount(a[i][k] & bt[j][k]) & 1;
        }
        if (parity != 0) {
          set(result[i], j);
        }
      }
    }
    return result;
  }

  private static long[] multiplyState(final long[][] matrix, final long[] state, final int n) {
    final int matrixSize = n * n;
    final long[] result = new long[stride(n)];
    for (int i = 0; i < matrixSize; ++i) {
      int parity = 0;
      for (int j = 0; j < state.length; ++j) {
        parity ^= Long.bitCount(matrix[i][j] & state[j]) & 1;
      }
      if (parity != 0) {
        set(result, i);
      }
    }
    return result;
  }

  /*
   * Calculate A^(2^k), retaining previously calculated powers.
   */
  private static void updateCache(final List<long[][]> cache, final int maxPower, final int n) {
    if (cache.isEmpty()) {
      cache.add(createMatrix(n, 0b1111, 2));
    }
    while (cache.size() <= maxPower) {
      final long[][] last = cache.get(cache.size() - 1);
      cache.add(multiply(last, last, n));
    }
  }

  /*
   * Calculate A^p using binary exponentiation.
   */
  private static long[][] matrixPower(final int n, final Z p, final List<long[][]> cache) {
    updateCache(cache, p.bitLength(), n);
    long[][] result = createMatrix(n, 0b0100, 2);
    Z remainder = p;
    int k = 0;
    while (remainder.signum() != 0) {
      if (remainder.testBit(0)) {
        result = multiply(result, cache.get(k), n);
      }
      remainder = remainder.shiftRight(1);
      ++k;
    }
    return result;
  }

  private static boolean same(final long[] a, final long[] b) {
    if (a.length != b.length) {
      return false;
    }
    for (int i = 0; i < a.length; ++i) {
      if (a[i] != b[i]) {
        return false;
      }
    }
    return true;
  }

  /*
   * Test whether the proposed cycle length works for the first cell,
   * after an initial transient of n^2 steps.
   */
  private static boolean isCycleLength(final int n, final Z period, final List<long[][]> cache) {
    final int matrixSize = n * n;
    updateCache(cache, period.add(Z.valueOf(matrixSize)).bitLength(), n);
    final long[] state = new long[stride(n)];
    set(state, 0);
    final long[] base = multiplyState(matrixPower(n, Z.valueOf(matrixSize), cache), state, n);
    final long[] test = multiplyState(matrixPower(n, period.add(Z.valueOf(matrixSize)), cache), state, n);
    return same(base, test);
  }

  /*
   * Validate the period for every possible single-cell initial state.
   */
  private static boolean validate(final int n, final Z period, final List<long[][]> cache) {
    final int matrixSize = n * n;
    final long[][] baseMatrix = matrixPower(n, Z.valueOf(matrixSize), cache);
    final long[][] testMatrix = matrixPower(n, period.add(Z.valueOf(matrixSize)), cache);
    for (int i = 0; i < matrixSize; ++i) {
      final long[] state = new long[stride(n)];
      set(state, i);
      if (!same(multiplyState(baseMatrix, state, n), multiplyState(testMatrix, state, n))) {
        return false;
      }
    }
    return true;
  }

  /**
   * Find a conservative period divisible by the actual period.
   */
  private static Z conservativePeriod(final int n, final List<long[][]> cache) {
    final int p = 32 - Integer.numberOfLeadingZeros(n);
    int multiplier = 1;
    while (true) {
      for (int k = multiplier * (n + 1); k >= 1; --k) {
        final Z period = Z.TWO.pow(p + multiplier - 1).multiply(Z.TWO.pow(k).subtract(Z.ONE));
        if (isCycleLength(n, period, cache)) {
          return period;
        }
      }
      ++multiplier;
    }
  }

  private static void factor(final Z n, final List<Z> factors) {
    if (n.equals(Z.ONE)) {
      return;
    }
    final FactorSequence fs = Jaguar.factor(n);
    for (final Z p : fs.toZArray()) {
      for (int k = 0; k < fs.getExponent(p); ++k) {
        factors.add(p);
      }
    }
  }


  private static Z minimizePeriod(final int n, final Z period, final List<long[][]> cache) {
    if (period.equals(Z.ONE)) {
      return Z.ONE;
    }
    final List<Z> factors = new ArrayList<>();
    factor(period, factors);
    factors.sort(Collections.reverseOrder());
    Z current = period;
    boolean minimal = false;
    int minIndex = 0;
    while (!minimal) {
      minimal = true;
      for (int i = minIndex; i < factors.size(); ++i) {
        final Z prime = factors.get(i);
        final Z candidate = current.divide(prime);
        if (isCycleLength(n, candidate, cache)) {
          current = candidate;
          factors.remove(i);
          minimal = false;
          break;
        } else {
          minIndex = i + 1;
        }
      }
    }
    if (!validate(n, current, cache)) {
      throw new IllegalStateException("Period validation failed");
    }
    return current;
  }

  @Override
  public Z next() {
    ++mN;
    final List<long[][]> cache = new ArrayList<>();
    final Z estimate = conservativePeriod(mN, cache);
    return minimizePeriod(mN, estimate, cache);
  }
}
