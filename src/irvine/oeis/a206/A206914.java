package irvine.oeis.a206;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a006.A006995;

/**
 * A206914 Least binary palindrome &gt;= n; the binary palindrome ceiling function.
 * @author Gregory Morse
 */
public class A206914 extends Sequence0 {

  private final A006995 mPalindromes = new A006995();
  private Z mCeiling = Z.ZERO;
  private long mN = -1;

  @Override
  public Z next() {
    ++mN;
    while (mCeiling.compareTo(mN) < 0) {
      mCeiling = mPalindromes.next();
    }
    return mCeiling;
  }
}
