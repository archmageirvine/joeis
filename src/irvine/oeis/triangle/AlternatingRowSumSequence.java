package irvine.oeis.triangle;

import java.util.function.IntUnaryOperator;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;

/**
 * Alternating sums of the successive rows of a table, starting each row with a plus sign.
 * @author Gregory Morse
 */
public class AlternatingRowSumSequence extends AbstractSequence {

  private final Sequence mSeq;
  private final IntUnaryOperator mLength;
  private int mN;

  /**
   * Construct the alternating row sums of a table.
   * @param offset index of the first row
   * @param seq underlying table, read by rows
   * @param length number of elements in the row at the given index
   */
  public AlternatingRowSumSequence(final int offset, final Sequence seq, final IntUnaryOperator length) {
    super(offset);
    mSeq = seq;
    mLength = length;
    mN = offset - 1;
  }

  @Override
  public Z next() {
    final int length = mLength.applyAsInt(++mN);
    Z sum = Z.ZERO;
    for (int k = 0; k < length; ++k) {
      final Z value = mSeq.next();
      sum = (k & 1) == 0 ? sum.add(value) : sum.subtract(value);
    }
    return sum;
  }
}
