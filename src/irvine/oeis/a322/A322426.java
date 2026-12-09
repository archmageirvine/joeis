package irvine.oeis.a322;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.LookToTheLeftSequence;

/**
 * A322426 Array read by downwards antidiagonals: A(n, k) is the k-th term of a "Look to the left" sequence starting with 1,2,...,n  (see A293630).
 * @author Gregory Morse
 */
public class A322426 extends AbstractSequence {
  private int mDiagonal = 1;
  private int mRow = 2;

  /** Construct the sequence. */
  public A322426() {
    super(2);
  }

  @Override
  public Z next() {
    if (mRow > mDiagonal) {
      ++mDiagonal;
      mRow = 2;
    }
    final int row = mRow++;
    final int column = mDiagonal + 1 - row;
    return column <= row ? Z.valueOf(column) : new LookToTheLeftSequence(row).a(column);
  }
}
