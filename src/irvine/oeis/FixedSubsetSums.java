package irvine.oeis;

import java.util.ArrayList;
import java.util.List;
import java.util.TreeSet;

import irvine.math.z.Z;

/**
 * Increasing sequence of sums of a fixed number of distinct terms.
 * @author Gregory Morse
 */
public class FixedSubsetSums extends AbstractSequence {

  private final Sequence mSeq;
  private final List<TreeSet<Z>> mSums = new ArrayList<>();
  private final int mK;
  private Z mNext;

  /**
   * Construct the sequence.
   * @param offset first index
   * @param seq strictly increasing infinite source
   * @param k positive number of summands
   */
  public FixedSubsetSums(final int offset, final Sequence seq, final int k) {
    super(offset);
    mSeq = seq;
    mK = k;
    for (int j = 0; j <= k; ++j) {
      mSums.add(new TreeSet<>());
    }
    mSums.get(0).add(Z.ZERO);
    mNext = seq.next();
  }

  @Override
  public Z next() {
    final TreeSet<Z> sums = mSums.get(mK);
    // The least possible unseen sum uses the next term and the first k-1 terms.
    while (sums.isEmpty() || sums.first().compareTo(mNext.add(mSums.get(mK - 1).first())) >= 0) {
      // Descending order prevents using the new term twice.
      for (int j = mK; j > 0; --j) {
        for (final Z s : mSums.get(j - 1)) {
          mSums.get(j).add(s.add(mNext));
        }
      }
      mNext = mSeq.next();
    }
    return sums.pollFirst();
  }
}
