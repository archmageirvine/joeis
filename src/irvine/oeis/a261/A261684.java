package irvine.oeis.a261;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a087.A087062;

/**
 * A261684 Array T(n,k) = lunar product n*k (n &gt;= 0, k &gt;= 0) read by antidiagonals.
 * @author Gregory Morse
 */
public class A261684 extends Sequence0 {

  private final A087062 mSeq = new A087062();
  private long mN;
  private long mK = -1;

  @Override
  public Z next() {
    if (++mK > mN) {
      ++mN;
      mK = 0;
    }
    return mK == 0 || mK == mN ? Z.ZERO : mSeq.next();
  }
}
