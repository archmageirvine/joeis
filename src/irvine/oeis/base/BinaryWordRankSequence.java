package irvine.oeis.base;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;

/**
 * Look up binary words in an ordering that lists each nonempty word once.
 * @author Gregory Morse
 */
public class BinaryWordRankSequence extends Sequence1 {

  /** Transform to apply before looking up the word. */
  public enum Operation {
    /** Look up the base-2 representation of each positive integer. */
    NUMERIC_RANK,
    /** Exchange zero and one in each word. */
    COMPLEMENT,
    /** Reverse each word. */
    REVERSAL
  }

  private final Sequence mOrder;
  private final Sequence mInputs;
  private final Operation mOperation;
  private final Map<Z, Z> mPositions = new HashMap<>();
  private Z mRank = Z.ZERO;
  private Z mN = Z.ZERO;

  /**
   * Construct the sequence of word positions.
   * @param words supplier of ordered words encoded with a leading 1 sentinel
   * @param operation transformation applied to each word, or to the binary expansion of each positive integer
   */
  protected BinaryWordRankSequence(final Supplier<Sequence> words, final Operation operation) {
    mOrder = words.get();
    mOperation = operation;
    mInputs = operation == Operation.NUMERIC_RANK ? null : words.get();
  }

  private Z query() {
    if (mOperation == Operation.NUMERIC_RANK) {
      mN = mN.add(1);
      return mN.setBit(mN.bitLength());
    }
    final Z word = mInputs.next();
    final int length = word.bitLength() - 1;
    if (mOperation == Operation.COMPLEMENT) {
      return word.xor(Z.ONE.shiftLeft(length).subtract(1));
    }
    Z reverse = Z.ONE;
    for (int k = 0; k < length; ++k) {
      reverse = reverse.multiply2().add(word.testBit(k) ? 1 : 0);
    }
    return reverse;
  }

  @Override
  public Z next() {
    final Z word = query();
    Z result;
    while ((result = mPositions.get(word)) == null) {
      mRank = mRank.add(1);
      mPositions.put(mOrder.next(), mRank);
    }
    return result;
  }
}
