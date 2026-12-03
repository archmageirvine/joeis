package irvine.oeis.base;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;

/**
 * Concatenate the nonempty binary words in the order induced by a partition
 * of the positive integers into an increasing sequence and its complement.
 * @author Gregory Morse
 */
public class InducedBinaryWordSequence extends Sequence1 {

  private final Sequence mWords;
  private Z mWord = Z.ZERO;
  private int mBit = -1;

  /**
   * Construct the concatenation.
   * @param partition an increasing sequence of positive integers with an infinite complement
   */
  protected InducedBinaryWordSequence(final Sequence partition) {
    mWords = words(partition);
  }

  /**
   * Generate the ordered words, each encoded in binary with a leading 1
   * sentinel to retain any zeroes at the start of the actual word.
   * @param partition an increasing sequence of positive integers with an infinite complement
   * @return the encoded nonempty words
   */
  public static Sequence words(final Sequence partition) {
    return new Sequence1() {
      private final List<Z> mWords = new ArrayList<>(List.of(Z.ONE));
      private Z mMember = partition.next();
      private int mZeroRank;
      private int mOneRank;

      @Override
      public Z next() {
        // The ranks count previous members of each part. Rank zero is the empty word.
        final boolean isMember = Z.valueOf(mWords.size()).equals(mMember);
        final Z tail = mWords.get(isMember ? mZeroRank++ : mOneRank++);
        final Z word = tail.add(Z.ONE.shiftLeft(tail.bitLength() - (isMember ? 1 : 0)));
        mWords.add(word);
        if (isMember) {
          mMember = partition.next();
        }
        return word;
      }
    };
  }

  /**
   * Count constant runs in a word encoded with a leading 1 sentinel.
   * @param word encoded nonempty binary word
   * @return the number of runs
   */
  public static Z runs(final Z word) {
    int runs = 1;
    for (int k = 0; k < word.bitLength() - 2; ++k) {
      if (word.testBit(k) != word.testBit(k + 1)) {
        ++runs;
      }
    }
    return Z.valueOf(runs);
  }

  @Override
  public Z next() {
    if (mBit < 0) {
      mWord = mWords.next();
      mBit = mWord.bitLength() - 2;
    }
    return mWord.testBit(mBit--) ? Z.ONE : Z.ZERO;
  }
}
