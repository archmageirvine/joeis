package irvine.oeis;

import java.util.Comparator;
import java.util.PriorityQueue;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Triangles with one angle twice another, and related reciprocal triples.
 * @author Gregory Morse
 */
public class CoprimeTriangleSequence extends Sequence1 {

  /** Key used to order the coprime pairs. */
  protected enum Order {
    PERIMETER, COMMON_SIDE, RECIPROCAL
  }

  /** Quantity emitted for each pair. */
  protected enum Measure {
    DISTINCT_KEY, LESSER, GREATER, COMMON, PERIMETER, TRIPLE, RECIPROCAL_B, RECIPROCAL_C
  }

  private static final class IndexedPair {
    private final long mR;
    private final long mS;
    private final Z mKey;

    private IndexedPair(final long r, final long s, final Z key) {
      mR = r;
      mS = s;
      mKey = key;
    }
  }

  private final Order mOrder;
  private final Measure mMeasure;
  private final PriorityQueue<IndexedPair> mPairs;
  private long mS = 2;
  private Z mLast = Z.ZERO;
  private Z[] mTriple;
  private int mComponent = 3;

  /**
   * Construct the required projection of the ordered coprime pairs.
   * @param order pair ordering
   * @param measure projection or statistic
   */
  protected CoprimeTriangleSequence(final Order order, final Measure measure) {
    mOrder = order;
    mMeasure = measure;
    mPairs = new PriorityQueue<>(Comparator.comparing((IndexedPair p) -> p.mKey)
      .thenComparingLong(p -> order == Order.RECIPROCAL ? -p.mS : p.mS));
  }

  private Z key(final long r, final long s) {
    final Z a = Z.valueOf(r);
    final Z b = Z.valueOf(s);
    switch (mOrder) {
      case COMMON_SIDE:
        return b.add(a).multiply(b.subtract(a));
      default:
        return b.multiply(b.add(a));
    }
  }

  private long first(final long s) {
    if (mOrder == Order.COMMON_SIDE) {
      return s - 1;
    }
    return mOrder == Order.RECIPROCAL ? 1 : s / 2 + 1;
  }

  private void offer(long r, final long s) {
    final int step = mOrder == Order.COMMON_SIDE ? -1 : 1;
    while (r < s && r >= (mOrder == Order.RECIPROCAL ? 1 : s / 2 + 1)) {
      if (Functions.GCD.l(r, s) == 1) {
        mPairs.add(new IndexedPair(r, s, key(r, s)));
        return;
      }
      r += step;
    }
  }

  private IndexedPair nextPair() {
    // For each s, r runs through a monotone stream. Its initial key
    // (before checking coprimality) is a monotone lower bound in s.
    while (mPairs.isEmpty() || key(first(mS), mS).compareTo(mPairs.peek().mKey) <= 0) {
      offer(first(mS), mS);
      ++mS;
    }
    final IndexedPair pair = mPairs.remove();
    offer(pair.mR + (mOrder == Order.COMMON_SIDE ? -1 : 1), pair.mS);
    return pair;
  }

  @Override
  public Z next() {
    if (mMeasure == Measure.TRIPLE && mComponent < 3) {
      return mTriple[mComponent++];
    }
    IndexedPair pair = nextPair();
    if (mMeasure == Measure.DISTINCT_KEY) {
      while (pair.mKey.equals(mLast)) {
        pair = nextPair();
      }
      mLast = pair.mKey;
      return mLast;
    }
    final Z r = Z.valueOf(pair.mR);
    final Z s = Z.valueOf(pair.mS);
    // The angled triangle has sides r^2, r*s and s^2-r^2,
    // with the first opposite the smaller of the two related angles.
    final Z a = r.square();
    final Z b = r.multiply(s);
    final Z c = s.add(r).multiply(s.subtract(r));
    switch (mMeasure) {
      case LESSER:
        return a;
      case GREATER:
      case RECIPROCAL_C:
        return b;
      case COMMON:
        return c;
      case PERIMETER:
        return s.multiply(s.add(r));
      case RECIPROCAL_B:
        return r.multiply(r.add(s));
      default:
        mTriple = new Z[] {c, b, a};
        mComponent = 1;
        return c;
    }
  }
}
