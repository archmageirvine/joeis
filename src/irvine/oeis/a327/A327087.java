package irvine.oeis.a327;

import irvine.math.polynomial.CycleIndex;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A327087 Triangle read by rows: T(n,k) is the number of oriented colorings of the edges of a regular n-dimensional simplex using exactly k colors. Row n has (n+1)*n/2 columns.
 * @author Gregory Morse
 */
public class A327087 extends Sequence1 {

  private final boolean mOriented;
  private int mN = 0;
  private int mK = 0;
  private Z[] mRow = new Z[0];

  A327087(final boolean oriented) {
    mOriented = oriented;
  }

  /** Construct the sequence. */
  public A327087() {
    this(true);
  }

  @Override
  public Z next() {
    if (mK == mRow.length) {
      final CycleIndex edges = A327083.edges(++mN, mOriented);
      mRow = new Z[mN * (mN + 1) / 2 + 1];
      mRow[0] = Z.ZERO;
      for (int j = 1; j < mRow.length; ++j) {
        mRow[j] = edges.eval(j).toZ();
      }
      // Forward differences at zero select colorings using every color.
      for (int j = 1; j < mRow.length; ++j) {
        for (int i = mRow.length - 1; i >= j; --i) {
          mRow[i] = mRow[i].subtract(mRow[i - 1]);
        }
      }
      mK = 1;
    }
    return mRow[mK++];
  }
}
