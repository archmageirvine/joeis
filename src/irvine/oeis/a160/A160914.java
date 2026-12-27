package irvine.oeis.a160;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a168.A168380;

/**
 * A160914 Extended s-block elements for Janet table.
 * @author Gregory Morse
 */
public class A160914 extends Sequence1 {

  private final A168380 mEnds = new A168380();
  private final int mWidth;
  private final int mRight;
  private Z mElement;
  private int mRemaining = 0;

  /**
   * Construct the sequence for a specified orbital block.
   * @param l angular momentum quantum number
   */
  public A160914(final int l) {
    mWidth = 2 * (2 * l + 1);
    mRight = 2 * l * l;
    mEnds.skip(2 * l);
  }

  /** Construct the sequence. */
  public A160914() {
    this(0);
  }

  @Override
  public Z next() {
    if (mRemaining == 0) {
      mElement = mEnds.next().subtract(mRight + mWidth);
      mRemaining = mWidth;
    }
    --mRemaining;
    mElement = mElement.add(1);
    return mElement;
  }
}
