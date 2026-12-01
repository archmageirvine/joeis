package irvine.oeis.a399;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.RecursiveTask;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A399775 Number of ordered pairs of topologies on {1..n} whose interior operators commute.
 * @author Sean A. Irvine
 */
public class A399775 extends Sequence1 {

  private int mN = 0;

  private static final int GENERATE_SPLIT_DEPTH = 4;
  private static final int COUNT_THRESHOLD = 16;

  private static boolean isTransitive(final int[] rows) {
    for (final int r : rows) {
      for (int j = 0; j < rows.length; ++j) {
        if ((r & (1 << j)) != 0 && (rows[j] & ~r) != 0) {
          return false;
        }
      }
    }
    return true;
  }

  private static int[] makeOperation(final int[] rows, final int n) {
    final int size = 1 << n;
    final int[] op = new int[size];
    for (int s = 0; s < size; ++s) {
      int result = 0;
      for (int i = 0; i < n; ++i) {
        if ((rows[i] & s) == rows[i]) {
          result |= 1 << i;
        }
      }
      op[s] = result;
    }
    return op;
  }

  /*
   * Enumerate the remaining edges sequentially.
   */
  private static void generate(final int pos, final int[][] pairs, final int[] rows, final int n, final List<int[]> operations) {
    if (pos == pairs.length) {
      if (isTransitive(rows)) {
        operations.add(makeOperation(rows, n));
      }
      return;
    }
    // Edge absent.
    generate(pos + 1, pairs, rows, n, operations);
    // Edge present.
    final int i = pairs[pos][0];
    final int j = pairs[pos][1];
    rows[i] |= 1 << j;
    generate(pos + 1, pairs, rows, n, operations);
    // Undo edge.
    rows[i] &= ~(1 << j);
  }

  /*
   * Parallel preorder generation.
   */
  private static class GenerateTask extends RecursiveTask<List<int[]>> {
    private final int mPos;
    private final int[][] mPairs;
    private final int[] mRows;
    private final int mN;

    GenerateTask(final int pos, final int[][] pairs, final int[] rows, final int n) {
      mPos = pos;
      mPairs = pairs;
      mRows = rows;
      mN = n;
    }

    @Override
    protected List<int[]> compute() {
      if (mPos >= Math.min(GENERATE_SPLIT_DEPTH, mPairs.length)) {
        final List<int[]> result = new ArrayList<>();
        generate(mPos, mPairs, mRows, mN, result);
        return result;
      }
      // Branch 1: edge absent.
      final GenerateTask absent = new GenerateTask(mPos + 1, mPairs, mRows.clone(), mN);
      // Branch 2: edge present.
      final int[] presentRows = mRows.clone();
      final int i = mPairs[mPos][0];
      final int j = mPairs[mPos][1];
      presentRows[i] |= 1 << j;
      final GenerateTask present = new GenerateTask(mPos + 1, mPairs, presentRows, mN);
      absent.fork();
      final List<int[]> right = present.compute();
      final List<int[]> left = absent.join();
      left.addAll(right);
      return left;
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
   * Count commuting ordered pairs in parallel.
   */
  private static class CountTask extends RecursiveTask<Z> {
    private final List<int[]> mOperations;
    private final int mLo;
    private final int mHi;

    CountTask(final List<int[]> operations, final int lo, final int hi) {
      mOperations = operations;
      mLo = lo;
      mHi = hi;
    }

    @Override
    protected Z compute() {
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
        return Z.valueOf(count);
      }

      final int mid = (mLo + mHi) >>> 1;
      final CountTask left = new CountTask(mOperations, mLo, mid);
      final CountTask right = new CountTask(mOperations, mid, mHi);

      left.fork();
      final Z r = right.compute();
      return left.join().add(r);
    }
  }

  @Override
  public Z next() {
    ++mN;

    final int threads = Math.max(1, Integer.getInteger("oeis.threads", Runtime.getRuntime().availableProcessors()));
    final ForkJoinPool pool = new ForkJoinPool(threads);
    try {
      // Generate preorders on the entire ground set.
      final List<int[]> operations = pool.invoke(new GenerateTask(0, makePairs(mN), initialRows(mN), mN));
      // Count ordered commuting pairs.
      return pool.invoke(new CountTask(operations, 0, operations.size()));
    } finally {
      pool.shutdown();
    }
  }

  private static int[][] makePairs(final int n) {
    final int[][] pairs = new int[n * (n - 1)][2];
    int k = 0;
    for (int i = 0; i < n; ++i) {
      for (int j = 0; j < n; ++j) {
        if (i != j) {
          pairs[k][0] = i;
          pairs[k][1] = j;
          ++k;
        }
      }
    }
    return pairs;
  }

  private static int[] initialRows(final int n) {
    final int[] rows = new int[n];
    for (int i = 0; i < n; ++i) {
      rows[i] = 1 << i;
    }
    return rows;
  }
}
