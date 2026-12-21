package irvine.oeis.a367;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.tree.ChristmasTreePattern;

/**
 * A367508 Iterates of the Christmas tree pattern map, read by rows, with leading zeros removed and interpreted as decimal numbers (see description in Comments).
 * @author Gregory Morse
 */
public class A367508 extends Sequence1 {

  private final ChristmasTreePattern mPattern = new ChristmasTreePattern();
  private final int mRadix;
  private String[] mRow = new String[0];
  private int mIndex = 0;

  /**
   * Construct the sequence.
   * @param radix base for reading the words
   */
  protected A367508(final int radix) {
    mRadix = radix;
  }

  /** Construct the sequence. */
  public A367508() {
    this(10);
  }

  @Override
  public Z next() {
    if (mIndex == mRow.length) {
      mRow = mPattern.nextRow();
      mIndex = 0;
    }
    return new Z(mRow[mIndex++], mRadix);
  }
}
