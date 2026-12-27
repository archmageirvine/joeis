package irvine.oeis.a227;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A227532 Logarithmic derivative, wrt x, of triangle A227543, as read by terms k=0..n*(n-1)/2 in rows n&gt;=1.
 * @author Gregory Morse
 */
public class A227532 extends Sequence1 {

  private final A227543 mSource = new A227543();
  private final List<Z[]> mCatalan = new ArrayList<>();
  private final List<Z[]> mDerivative = new ArrayList<>();
  private Z[] mRow = {};
  private int mN = 0;
  private int mK = 0;

  /** Construct the sequence. */
  public A227532() {
    mCatalan.add(new Z[] {mSource.next()});
    mDerivative.add(mRow);
  }

  @Override
  public Z next() {
    if (mK == mRow.length) {
      ++mN;
      final Z[] c = new Z[1 + mN * (mN - 1) / 2];
      mRow = new Z[c.length];
      for (int k = 0; k < c.length; ++k) {
        c[k] = mSource.next();
        mRow[k] = c[k].multiply(mN);
      }
      // If T=x*A'/A then A*T=x*A'. Subtract the known lower rows.
      for (int i = 1; i < mN; ++i) {
        final Z[] a = mCatalan.get(i);
        final Z[] b = mDerivative.get(mN - i);
        for (int j = 0; j < a.length; ++j) {
          for (int k = 0; k < b.length; ++k) {
            mRow[j + k] = mRow[j + k].subtract(a[j].multiply(b[k]));
          }
        }
      }
      mCatalan.add(c);
      mDerivative.add(mRow);
      mK = 0;
    }
    return mRow[mK++];
  }
}
