package irvine.oeis.a399;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.RecursiveAction;
import java.util.concurrent.RecursiveTask;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A399085 Number of ordered pairs of topologies on subsets of {1..n} whose interior operators commute.
 * @author Sean A. Irvine
 */
public class A399085 extends Sequence1 {

  private int mN = 0;

  private static final int GENERATE_THRESHOLD = 1;
  private static final int COUNT_THRESHOLD = 16;

  private static boolean isTransitive(final int[] rows, final int[] elements) {
    for (final int r : rows) {
      for (int j = 0; j < rows.length; ++j) {
        if ((r & (1 << elements[j])) != 0 && (rows[j] & ~r) != 0) {
          return false;
        }
      }
    }
    return true;
  }

  private static int[] makeOperation(final int[] rows, final int[] elements, final int size) {
    final int[] op = new int[size];
    for (int s = 0; s < size; ++s) {
      int result = 0;
      for (int i = 0; i < elements.length; ++i) {
        if ((rows[i] & s) == rows[i]) {
          result |= 1 << elements[i];
        }
      }
      op[s] = result;
    }
    return op;
  }

  private static void generatePreorders(final int pos, final int[][] pairs, final int[] rows, final int[] elements, final int size, final List<int[]> operations) {
    if (pos == pairs.length) {
      if (isTransitive(rows, elements)) {
        operations.add(makeOperation(rows, elements, size));
      }
      return;
    }
    // Edge absent.
    generatePreorders(pos + 1, pairs, rows, elements, size, operations);
    // Edge present.
    final int i = pairs[pos][0];
    final int j = pairs[pos][1];
    rows[i] |= 1 << elements[j];
    generatePreorders(pos + 1, pairs, rows, elements, size, operations);
    // Undo edge.
    rows[i] &= ~(1 << elements[j]);
  }

  private static List<int[]> generateForSubset(final int u, final int n) {
    final int size = 1 << n;
    final int m = Integer.bitCount(u);
    final int[] elements = new int[m];
    int k = 0;
    for (int i = 0; i < n; ++i) {
      if ((u & (1 << i)) != 0) {
        elements[k++] = i;
      }
    }
    final int[] rows = new int[m];
    for (int i = 0; i < m; ++i) {
      rows[i] = 1 << elements[i];
    }
    final int[][] pairs = new int[m * (m - 1)][2];
    k = 0;
    for (int i = 0; i < m; ++i) {
      for (int j = 0; j < m; ++j) {
        if (i != j) {
          pairs[k][0] = i;
          pairs[k][1] = j;
          ++k;
        }
      }
    }

    final List<int[]> operations = new ArrayList<>();
    generatePreorders(0, pairs, rows, elements, size, operations);
    return operations;
  }

  /**
   * Generate operations for a range of underlying subsets.
   */
  private static class GenerateTask extends RecursiveAction {
    private final int mLo;
    private final int mHi;
    private final int mN;
    private final List<int[]>[] mResults;

    GenerateTask(final int lo, final int hi, final int n, final List<int[]>[] results) {
      mLo = lo;
      mHi = hi;
      mN = n;
      mResults = results;
    }

    @Override
    protected void compute() {
      if (mHi - mLo <= GENERATE_THRESHOLD) {
        for (int u = mLo; u < mHi; ++u) {
          mResults[u] = generateForSubset(u, mN);
        }
      } else {
        final int mid = (mLo + mHi) >>> 1;
        invokeAll(
          new GenerateTask(mLo, mid, mN, mResults),
          new GenerateTask(mid, mHi, mN, mResults)
        );
      }
    }
  }

  private static boolean commute(final int[] a, final int[] b) {
    for (int s = 0; s < a.length; ++s) {
      if (a[b[s]] != b[a[s]]) {
        return false;
      }
    }
    return true;
  }

  /**
   * Count commuting pairs for a range of first operations.
   */
  private static class CountTask extends RecursiveTask<Long> {
    private final List<int[]> mOperations;
    private final int mLo;
    private final int mHi;

    CountTask(final List<int[]> operations, final int lo, final int hi) {
      mOperations = operations;
      mLo = lo;
      mHi = hi;
    }

    @Override
    protected Long compute() {
      if (mHi - mLo <= COUNT_THRESHOLD) {
        long count = 0;
        for (int i = mLo; i < mHi; ++i) {
          final int[] a = mOperations.get(i);
          for (final int[] b : mOperations) {
            if (commute(a, b)) {
              ++count;
            }
          }
        }
        return count;
      }

      final int mid = (mLo + mHi) >>> 1;
      final CountTask left = new CountTask(mOperations, mLo, mid);
      final CountTask right = new CountTask(mOperations, mid, mHi);
      left.fork();
      final long r = right.compute();
      return left.join() + r;
    }
  }

  @Override
  public Z next() {
    ++mN;
    final int size = 1 << mN;
    final int threads = Integer.getInteger("oeis.threads", Runtime.getRuntime().availableProcessors());
    final ForkJoinPool pool = new ForkJoinPool(threads);
    try {
      @SuppressWarnings("unchecked") final List<int[]>[] results = new List[size];
      // Parallel operation generation.
      pool.invoke(new GenerateTask(0, size, mN, results));
      // Combine the operations in subset order.
      final List<int[]> operations = new ArrayList<>();
      for (final List<int[]> result : results) {
        operations.addAll(result);
      }
      // Parallel commutativity testing.
      final long count = pool.invoke(new CountTask(operations, 0, operations.size()));
      return Z.valueOf(count);
    } finally {
      pool.shutdown();
    }
  }
}

