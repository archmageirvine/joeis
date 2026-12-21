package irvine.oeis.a364;

import irvine.math.z.Z;
import irvine.oeis.a274.A274537;
import irvine.oeis.triangle.RowSumSequence;

/**
 * A364267 Total number of blocks in all set partitions of [n] such that each element is contained in a block whose index parity coincides with the parity of the element.
 * @author Gregory Morse
 */
public class A364267 extends RowSumSequence {

  /** Construct the sequence. */
  public A364267() {
    super(0, new A274537());
  }

  @Override
  public Z next() {
    Z sum = Z.ZERO;
    for (int k = 0; k <= mRow; ++k) {
      sum = sum.add(mSeq.next().multiply(k));
    }
    ++mRow;
    return sum;
  }
}
