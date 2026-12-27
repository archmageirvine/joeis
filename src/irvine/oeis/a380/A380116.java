package irvine.oeis.a380;

import irvine.math.z.Z;
import irvine.oeis.a011.A011971;
import irvine.oeis.triangle.RowSumSequence;

/**
 * A380116 a(n) = Sum_{k=0..n} A011971(n, k)*k. The Aitken-Bell triangle considered as a linear transform applied to the nonnegative numbers.
 * @author Gregory Morse
 */
public class A380116 extends RowSumSequence {

  @Override
  public Z next() {
    Z sum = Z.ZERO;
    for (int k = 0; k <= mRow; ++k) {
      sum = sum.add(mSeq.next().multiply(k));
    }
    ++mRow;
    return sum;
  }

  /** Construct the sequence. */
  public A380116() {
    super(0, new A011971());
  }
}
