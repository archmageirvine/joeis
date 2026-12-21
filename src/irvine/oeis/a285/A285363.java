package irvine.oeis.a285;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A285363 Sum of the entries in the first blocks of all set partitions of [n].
 * @author Gregory Morse
 */
public class A285363 extends AbstractSequence {

  private final int mBlock;
  private final List<Z> mCounts = new ArrayList<>();
  private final List<Z> mSums = new ArrayList<>();

  protected A285363(final int block) {
    super(block);
    mBlock = block;
    mCounts.add(Z.ONE);
    mSums.add(Z.ZERO);
  }

  /** Construct the sequence. */
  public A285363() {
    this(1);
  }

  @Override
  public Z next() {
    Z total;
    do {
      total = Z.ZERO;
      final int n = mCounts.size();
      mCounts.add(Z.ZERO);
      mSums.add(Z.ZERO);
      // Insert n into an existing block or start the last block.
      for (int k = n; k > 0; --k) {
        final Z count = mCounts.get(k);
        final Z prev = mCounts.get(k - 1);
        mCounts.set(k, count.multiply(k).add(prev));
        if (k >= mBlock) {
          // Exactly one insertion adds n to the designated block.
          final Z added = k == mBlock ? count.add(prev) : count;
          final Z sum = mSums.get(k).multiply(k).add(mSums.get(k - 1)).add(added.multiply(n));
          mSums.set(k, sum);
          total = total.add(sum);
        }
      }
      mCounts.set(0, Z.ZERO);
    } while (mCounts.size() <= mBlock);
    return total;
  }
}
