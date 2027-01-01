package irvine.oeis.a323;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a000.A000111;

/**
 * A323833 A Seidel matrix A(n,k) read by antidiagonals upwards.
 * @author Gregory Morse
 */
public class A323833 extends Sequence0 {

  private final A000111 mEuler = new A000111();
  private final boolean mUp;
  private Z[] mRow = new Z[0];
  private int mK = 0;

  protected A323833(final boolean up) {
    mUp = up;
  }

  /** Construct the sequence. */
  public A323833() {
    this(true);
  }

  @Override
  public Z next() {
    if (mK == mRow.length) {
      final int n = mRow.length;
      final Z[] row = new Z[n + 1];
      final Z e = mEuler.next();
      final int phase = mUp ? n : n - 1;
      row[0] = n == 0 ? Z.ZERO : (phase & 2) == 0 ? e : e.negate();
      for (int k = 1; k <= n; ++k) {
        row[k] = row[k - 1].add(mRow[k - 1]);
      }
      mRow = row;
      mK = 0;
    }
    return mRow[mUp ? mRow.length - 1 - mK++ : mK++];
  }
}
