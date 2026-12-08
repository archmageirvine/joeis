package irvine.oeis.a274;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;
import irvine.oeis.a269.A269526;

/**
 * A274530 Sum of the n-th antidiagonal of infinite Sudoku-type array A269526.
 * @author Gregory Morse
 */
public class A274530 extends AbstractSequence {

  /** Construct the sequence. */
  public A274530() {
    super(1);
  }

  private final Sequence mA = new A269526();
  private int mN = 0;
  @Override
  public Z next() {
    Z sum = Z.ZERO;
    for (int k = ++mN; k > 0; --k) {
      sum = sum.add(mA.next());
    }
    return sum;
  }
}
