package irvine.oeis.transform;

import java.util.LinkedList;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;

/**
 * Extend a block at each successive occurrence in a recurrent word.
 * @author Gregory Morse
 */
public class LimitBlockSequence extends AbstractSequence {

  private final Sequence mSource;
  private final boolean mReverse;
  private final boolean mIndices;
  private final LinkedList<Z> mWindow = new LinkedList<>();
  private final LinkedList<Z> mBlock = new LinkedList<>();
  private long mPosition;
  private int mInitial;

  /**
   * Construct the sequence.
   * @param offset sequence offset
   * @param source recurrent word
   * @param start number of terms to skip
   * @param length initial block length
   * @param reverse extend to the left instead of the right
   * @param indices return occurrence indices instead of letters
   */
  public LimitBlockSequence(final int offset, final Sequence source, final int start, final int length, final boolean reverse, final boolean indices) {
    super(offset);
    mSource = source.skip(start);
    mReverse = reverse;
    mIndices = indices;
    mPosition = offset + start + (reverse ? length - 1 : 0);
    for (int k = 0; k < length; ++k) {
      mBlock.add(mSource.next());
    }
    mWindow.addAll(mBlock);
    mInitial = indices ? 1 : length;
  }

  @Override
  public Z next() {
    if (mInitial > 0) {
      --mInitial;
      return mIndices ? Z.valueOf(mPosition) : mBlock.get(mReverse ? mInitial : mBlock.size() - 1 - mInitial);
    }
    // Slide one letter at a time: successive occurrences may overlap.
    Z left;
    do {
      left = mWindow.removeFirst();
      mWindow.addLast(mSource.next());
      ++mPosition;
    } while (!mWindow.equals(mBlock));
    final Z letter = mReverse ? left : mSource.next();
    if (mReverse) {
      mWindow.addFirst(letter);
      mBlock.addFirst(letter);
    } else {
      mWindow.addLast(letter);
      mBlock.addLast(letter);
    }
    return mIndices ? Z.valueOf(mPosition) : letter;
  }
}
