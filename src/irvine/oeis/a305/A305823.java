package irvine.oeis.a305;

import irvine.math.z.Z;
import irvine.oeis.a274.A274581;
import irvine.oeis.triangle.RowSumSequence;

/**
 * A305823 Total number of blocks in all set partitions of [n] with alternating parity of elements.
 * @author Gregory Morse
 */
public class A305823 extends RowSumSequence {

  /** Construct the sequence. */
  public A305823() {
    super(0, new A274581());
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
