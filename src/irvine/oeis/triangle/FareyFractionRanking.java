package irvine.oeis.triangle;

import java.util.Comparator;
import java.util.PriorityQueue;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Ranks reduced fractions by the Manhattan or squared Euclidean norm.
 * @author Gregory Morse
 */
public class FareyFractionRanking extends Sequence1 {
  private static final class FractionEntry {
    private final long mNumerator;
    private final long mDenominator;
    private final Z mWeight;

    private FractionEntry(final long numerator, final long denominator, final Z weight) {
      mNumerator = numerator;
      mDenominator = denominator;
      mWeight = weight;
    }
  }

  private final PriorityQueue<FractionEntry> mQueue = new PriorityQueue<>(
    Comparator.<FractionEntry, Z>comparing(f -> f.mWeight).thenComparingLong(f -> f.mDenominator));
  private final boolean mSquare;
  private final boolean mDenominator;
  private long mNewDenominator = 2;

  /**
   * Choose the ranking and output.
   * @param square whether to rank by the squared Euclidean norm
   * @param denominator whether to return denominators
   */
  protected FareyFractionRanking(final boolean square, final boolean denominator) {
    mSquare = square;
    mDenominator = denominator;
    mQueue.add(new FractionEntry(0, 1, Z.ONE));
  }

  private Z weight(final long numerator, final long denominator) {
    final Z d = Z.valueOf(denominator);
    return mSquare ? d.square().add(Z.valueOf(numerator).square()) : d.add(numerator);
  }

  @Override
  public Z next() {
    Z minimum = weight(1, mNewDenominator);
    while (mQueue.isEmpty() || minimum.compareTo(mQueue.peek().mWeight) <= 0) {
      mQueue.add(new FractionEntry(1, mNewDenominator, minimum));
      minimum = weight(1, ++mNewDenominator);
    }
    final FractionEntry next = mQueue.remove();
    final long denominator = next.mDenominator;
    for (long p = next.mNumerator + 1; p <= denominator; ++p) {
      if (Functions.GCD.l(p, denominator) == 1) {
        mQueue.add(new FractionEntry(p, denominator, weight(p, denominator)));
        break;
      }
    }
    return Z.valueOf(mDenominator ? denominator : next.mNumerator);
  }
}
