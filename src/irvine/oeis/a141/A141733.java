package irvine.oeis.a141;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A141733 Binary digits, representing the rows of triangle A141727, written in base 10.
 * @author Gregory Morse
 */
public class A141733 extends AbstractSequence {

  private final boolean mComplement;
  private Z mRow;
  private int mWidth = -1;

  protected A141733(final int offset, final Z seed, final boolean complement) {
    super(offset);
    mRow = seed;
    mComplement = complement;
  }

  /** Construct the sequence. */
  public A141733() {
    this(1, Z.ONE, false);
  }

  @Override
  public Z next() {
    mWidth += 2;
    if (mWidth > 1) {
      // First take the parity of the three neighbors above each cell.
      mRow = mRow.xor(mRow.shiftLeft(1)).xor(mRow.shiftLeft(2));
      if (mComplement) {
        mRow = mRow.xor(Z.ONE.shiftLeft(mWidth).subtract(1));
      }
      // Including the left neighbor means taking prefix parities.
      for (int j = 1; j > 0 && j < mWidth; j <<= 1) {
        mRow = mRow.xor(mRow.shiftRight(j));
      }
    }
    return mRow;
  }
}
