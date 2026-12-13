package irvine.oeis;

import java.util.BitSet;
import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;

/**
 * Least unused positive integers giving fibbinary products of adjacent terms.
 * @author Gregory Morse
 */
public class GreedyFibbinaryProduct extends Sequence1 {

  private static final int PACKED_BITS = 23;
  private static final int PACKED_LIMIT = 1 << PACKED_BITS;
  private final BitSet mUsed = new BitSet();
  private final Set<Z> mLargeUsed = new HashSet<>();
  private final int mOffset;
  private final long[] mInitial;
  private final boolean mTriple;
  private int mSeedIndex = 0;
  private Z mLeast = Z.ONE;
  private Z mPrevious = null;
  private Z mPenultimate = null;

  /**
   * Choose the first value and the adjustment to each product.
   * @param seed positive first value
   * @param offset product adjustment (zero or one)
   */
  protected GreedyFibbinaryProduct(final long seed, final int offset) {
    this(false, offset, seed);
  }

  /**
   * Choose whether to use products of pairs or triples.
   * @param triple true to include the preceding two terms in each product
   * @param offset product adjustment (zero or one)
   * @param initial distinct positive initial terms
   */
  protected GreedyFibbinaryProduct(final boolean triple, final int offset, final long... initial) {
    mInitial = initial.clone();
    mOffset = offset;
    mTriple = triple;
  }

  private Z unused(final Z start) {
    Z k = start;
    if (k.bitLength() <= PACKED_BITS) {
      k = Z.valueOf(mUsed.nextClearBit(k.intValueExact()));
    }
    while (mLargeUsed.contains(k)) {
      k = k.add(1);
    }
    return k;
  }

  private long packedCandidate(final long start, final long previous) {
    long k = start;
    while (k < PACKED_LIMIT) {
      k = mUsed.nextClearBit((int) k);
      if (k >= PACKED_LIMIT) {
        break;
      }
      final long product = previous * k + mOffset;
      final long overlap = product & (product >>> 1);
      if (overlap == 0) {
        return k;
      }
      final long highest = Long.highestOneBit(overlap);
      // Repair the first invalid adjacent pair by increasing the nearest
      // possible higher bit; no smaller fibbinary product can work.
      final int shift = Long.numberOfTrailingZeros(~(product | (product >>> 1) | highest | (highest - 1)));
      final long bound = ((product >>> shift) + 1) << shift;
      k = (bound - mOffset + previous - 1) / previous;
    }
    return k;
  }

  private Z candidate(final Z factor) {
    Z k = mLeast;
    if (factor.bitLength() < Long.SIZE - PACKED_BITS - 1 && k.bitLength() <= PACKED_BITS) {
      k = Z.valueOf(packedCandidate(k.longValueExact(), factor.longValueExact()));
      if (k.bitLength() <= PACKED_BITS) {
        return k;
      }
    }
    while (true) {
      k = unused(k);
      final Z product = factor.multiply(k).add(mOffset);
      final Z high = product.shiftRight(1);
      final Z overlap = product.and(high);
      if (overlap.isZero()) {
        return k;
      }
      final Z low = Z.ONE.shiftLeft(overlap.bitLength()).subtract(1);
      final int shift = product.or(high).or(low).add(1).getLowestSetBit();
      final Z bound = product.shiftRight(shift).add(1).shiftLeft(shift);
      k = bound.subtract(mOffset).add(factor).subtract(1).divide(factor);
    }
  }

  @Override
  public Z next() {
    final Z next = mSeedIndex < mInitial.length ? Z.valueOf(mInitial[mSeedIndex++])
      : candidate(mTriple ? mPrevious.multiply(mPenultimate) : mPrevious);
    mPenultimate = mPrevious;
    mPrevious = next;
    if (mPrevious.bitLength() <= PACKED_BITS) {
      mUsed.set(mPrevious.intValueExact());
    } else {
      mLargeUsed.add(mPrevious);
    }
    if (mPrevious.equals(mLeast)) {
      mLeast = unused(mLeast.add(1));
    }
    return mPrevious;
  }
}
