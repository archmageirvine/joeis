package irvine.oeis.a399;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A399727 Irregular triangular array read by rows. T(n,k) is the number of subsets S of [n] such that |S|*(n-|S|) = k, 0&lt;=k&lt;=A002620(n), n&gt;=0.
 * @author Gregory Morse
 */
public class A399727 extends Sequence0 {

  private long mN = 0;
  private long mK = -1;
  private long mSize = 0;

  @Override
  public Z next() {
    if (++mK > mSize * (mN - mSize)) {
      ++mN;
      mK = 0;
      mSize = 0;
    }
    if (mK == mSize * (mN - mSize)) {
      final long size = mSize;
      if (mSize < mN / 2) {
        ++mSize;
      }
      final Z value = Binomial.binomial(mN, size);
      return size == mN - size ? value : value.multiply2();
    }
    return Z.ZERO;
  }
}
