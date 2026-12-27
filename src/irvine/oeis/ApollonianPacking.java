package irvine.oeis;

import java.util.Map;
import java.util.TreeMap;

import irvine.math.z.Z;

/**
 * Integral Apollonian circle packings from reduced Descartes quadruples.
 * @author Gregory Morse
 */
public class ApollonianPacking extends AbstractSequence {

  /** Output order. */
  public enum Order {
    /** Distinct curvatures in increasing order. */
    DISTINCT,
    /** Multiplicities of the distinct curvatures. */
    FREQUENCY,
    /** All curvatures by generation, sorted within each generation. */
    GENERATION
  }

  private final Order mOrder;
  private final long[] mRoot;
  private final TreeMap<Long, Long> mCounts = new TreeMap<>();
  private long mLimit = 0;
  private long mStart = Long.MIN_VALUE;
  private int mDepth = -1;

  /**
   * Construct the packing.
   * @param offset sequence offset
   * @param order output order
   * @param a first curvature
   * @param b second curvature
   * @param c third curvature
   * @param d fourth curvature
   */
  public ApollonianPacking(final int offset, final Order order, final long a, final long b, final long c, final long d) {
    super(offset);
    mOrder = order;
    mRoot = new long[] {a, b, c, d};
  }

  private void record(final long k, final int depth) {
    if (mOrder == Order.GENERATION ? depth == mDepth : k >= mStart && k < mLimit) {
      mCounts.merge(k, 1L, Long::sum);
    }
  }

  private void visit(final int last, final int depth) {
    if (mOrder == Order.GENERATION && depth == mDepth) {
      return;
    }
    // Reflect in each gap other than the one just filled. The two
    // solutions of Descartes' equation sum to twice the other three.
    final long twice = Math.multiplyExact(2, Math.addExact(Math.addExact(mRoot[0], mRoot[1]), Math.addExact(mRoot[2], mRoot[3])));
    for (int j = 0; j < mRoot.length; ++j) {
      if (j != last) {
        final long old = mRoot[j];
        final long next = Math.subtractExact(twice, Math.multiplyExact(3, old));
        // An equal reflection of the root gives the mirror copy.
        if (next == old && (last >= 0 || mOrder == Order.DISTINCT)) {
          continue;
        }
        if (mOrder == Order.GENERATION || next < mLimit) {
          record(next, depth + 1);
          mRoot[j] = next;
          visit(j, depth + 1);
          mRoot[j] = old;
        }
      }
    }
  }

  @Override
  public Z next() {
    while (mCounts.isEmpty()) {
      // Curvatures increase below the root. Rebuild in doubling
      // ranges rather than keeping an unbounded priority queue.
      if (mOrder == Order.GENERATION) {
        ++mDepth;
      } else if (mLimit == 0) {
        mLimit = 64;
      } else {
        mStart = mLimit;
        mLimit = Math.multiplyExact(mLimit, 2);
      }
      for (final long k : mRoot) {
        record(k, 0);
      }
      visit(-1, 0);
    }
    final Map.Entry<Long, Long> e = mCounts.pollFirstEntry();
    if (mOrder == Order.GENERATION && e.getValue() > 1) {
      mCounts.put(e.getKey(), e.getValue() - 1);
    }
    return Z.valueOf(mOrder == Order.FREQUENCY ? e.getValue() : e.getKey());
  }
}
