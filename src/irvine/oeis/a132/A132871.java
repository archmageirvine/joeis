package irvine.oeis.a132;

import irvine.math.z.Z;
import irvine.oeis.triangle.RowSumSequence;

/**
 * A132871 Row sums of triangle A132870.
 * @author Gregory Morse
 */
public class A132871 extends RowSumSequence {

  @Override
  public Z next() {
    // The underlying triangle has rows 0 through 29.
    return mRow >= 30 ? null : super.next();
  }

  /** Construct the sequence. */
  public A132871() {
    super(0, new A132870());
  }
}
