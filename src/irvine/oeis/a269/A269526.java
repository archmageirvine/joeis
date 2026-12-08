package irvine.oeis.a269;

import irvine.math.z.Z;
import irvine.oeis.GreedyLineMex;
import irvine.oeis.triangle.UpperLeftTriangle;
import irvine.util.array.DynamicIntArray;

/**
 * A269526 Square array T(n,k) (n&gt;=1, k&gt;=1) read by antidiagonals upwards in which each term is the least positive integer satisfying the condition that no row, column, diagonal, or antidiagonal contains a repeated term.
 * value excluded from its row, column, diagonal, and antidiagonal.
 * @author Gregory Morse
 */
public class A269526 extends UpperLeftTriangle {

  private final GreedyLineMex mMex = new GreedyLineMex(true);
  private final DynamicIntArray mValues = new DynamicIntArray();
  private int mPosition = 0;
  private int mI = 1;
  private int mJ = 1;

  /** Construct the sequence. */
  public A269526() {
    super(1, 1, 1, 1);
    hasRAM(true);
  }

  private Z value(final int position) {
    while (mValues.length() <= position) {
      mValues.set(mValues.length(), mMex.fill(mJ, mI) + 1);
      if (--mI == 0) {
        mI = mJ + 1;
        mJ = 1;
      } else {
        ++mJ;
      }
    }
    return Z.valueOf(mValues.get(position));
  }

  @Override
  public Z matrixElement(final int i, final int j) {
    final long diagonal = (long) i + j - 2;
    return value(Math.toIntExact(diagonal * (diagonal + 1) / 2 + j - 1));
  }

  @Override
  public Z next() {
    return value(mPosition++);
  }
}
