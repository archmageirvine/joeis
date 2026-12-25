package irvine.oeis.transform;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.function.IntUnaryOperator;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Indices dividing the cumulative digit sum in a mixed-radix number system.
 * @author Gregory Morse
 */
public class MixedRadixPrefixDivisibility extends Sequence1 {
  private static final class Block {
    private final Z mStart;
    private final int mWidth;
    private final long mHighSum;

    private Block(final Z start, final int width, final long highSum) {
      mStart = start;
      mWidth = width;
      mHighSum = highSum;
    }
  }

  private final IntUnaryOperator mRadix;
  private final Deque<Block> mBlocks = new ArrayDeque<>();
  private final List<Z> mPlace = new ArrayList<>(List.of(Z.ONE));
  private final List<Z> mDeficit = new ArrayList<>(List.of(Z.ZERO));
  private final List<Z> mMean8 = new ArrayList<>(List.of(Z.ZERO));
  private Z mPrefixSum = Z.ZERO;
  private int mWidth = -1;

  /**
   * Construct the cumulative digit-sum search.
   * @param radix radix of each position, indexed from zero at the right
   */
  public MixedRadixPrefixDivisibility(final IntUnaryOperator radix) {
    mRadix = radix;
  }

  private void extend() {
    final int k = mPlace.size() - 1;
    final int r = mRadix.applyAsInt(k);
    final Z p = mPlace.get(k);
    mPlace.add(p.multiply(r));
    // Over a period the digit is uniform on 0..r-1. The maximum prefix
    // deficit from this mean is at most r^2 times the place value divided by 8.
    mDeficit.add(mDeficit.get(k).add(p.multiply((long) r * r)));
    mMean8.add(mMean8.get(k).add(4L * (r - 1)));
  }

  private static Z ceil(final Z value, final Z denom) {
    final Z[] qr = value.divideAndRemainder(denom);
    return qr[1].signum() > 0 ? qr[0].add(1) : qr[0];
  }

  private boolean canContainTerm(final Block block, final Z size, final Z mean8) {
    final Z initial = mPrefixSum.multiply(8);
    final Z highFirst = initial.add(mean8);
    final Z highLast = initial.add(mean8.multiply(size));
    final Z first = block.mStart.multiply(8);
    final Z last = block.mStart.add(size).subtract(1).multiply(8);
    final Z bound = mDeficit.get(block.mWidth);
    // Both bounds on the prefix average are linear fractional functions
    // with positive denominator, so their extrema occur at the endpoints.
    final Z lower = ceil(highFirst.subtract(bound), first).min(ceil(highLast.subtract(bound), last));
    final Z upper = highFirst.divide(first).max(highLast.divide(last));
    return lower.compareTo(upper) <= 0;
  }

  @Override
  public Z next() {
    while (true) {
      if (mBlocks.isEmpty()) {
        final Z place = mPlace.get(++mWidth);
        for (int digit = mRadix.applyAsInt(mWidth) - 1; digit >= 1; --digit) {
          mBlocks.push(new Block(place.multiply(digit), mWidth, digit));
        }
        extend();
      }
      final Block block = mBlocks.pop();
      final int width = block.mWidth;
      if (width == 0) {
        mPrefixSum = mPrefixSum.add(block.mHighSum);
        if (mPrefixSum.mod(block.mStart).isZero()) {
          return block.mStart;
        }
      } else {
        final Z size = mPlace.get(width);
        final Z mean8 = mMean8.get(width).add(Z.valueOf(block.mHighSum).multiply(8));
        if (canContainTerm(block, size, mean8)) {
          final Z place = mPlace.get(width - 1);
          for (int digit = mRadix.applyAsInt(width - 1) - 1; digit >= 0; --digit) {
            mBlocks.push(new Block(block.mStart.add(place.multiply(digit)), width - 1, block.mHighSum + digit));
          }
        } else {
          mPrefixSum = mPrefixSum.add(size.multiply(mean8).divide(8));
        }
      }
    }
  }
}
