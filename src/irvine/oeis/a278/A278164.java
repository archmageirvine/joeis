package irvine.oeis.a278;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000123;

/**
 * A278164 Irregular triangle read by rows: row n (n &gt;= 0) is obtained by listing numbers 0 .. A000123(n)-1.
 * @author Gregory Morse
 */
public class A278164 extends Sequence1 {

  private final A000123 mLengths = new A000123();
  private Z mLength = Z.ZERO;
  private Z mK = Z.ZERO;

  @Override
  public Z next() {
    if (mK.equals(mLength)) {
      mLength = mLengths.next();
      mK = Z.ZERO;
    }
    final Z result = mK;
    mK = mK.add(1);
    return result;
  }
}
