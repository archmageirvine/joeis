package irvine.oeis.a399;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;
import irvine.oeis.transform.HankelTransformSequence;

/**
 * A399156 Irregular triangle read by rows: T(n,k) is the determinant of the k X k Hankel matrix whose generic entry is M(i,j,n) = (i + j - 1)^n, with 0 &lt;= k &lt;= n + 1.
 * @author Gregory Morse
 */
public class A399156 extends Sequence0 {

  private int mN = -1;
  private int mK;
  private Sequence mRow;

  @Override
  public Z next() {
    if (mRow == null || mK > mN + 1) {
      final int exponent = ++mN;
      mK = 0;
      mRow = new HankelTransformSequence(0, new LambdaSequence(0, j -> Z.valueOf(j + 1).pow(exponent)));
    }
    ++mK;
    return mRow.next();
  }

  /** Construct the sequence. */
  public A399156() {
    super();
  }
}
