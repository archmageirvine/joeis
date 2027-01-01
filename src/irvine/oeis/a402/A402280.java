package irvine.oeis.a402;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a354.A354794;

/**
 * A402280 Irregular triangle read by rows: T(n,k) = k!*Sum_{j=0..k}(-1)^j*binomial(n,j)*A354794(n-j+1, k-j+1), for 0 &lt;= k &lt;= floor(n/2).
 * @author Gregory Morse
 */
public class A402280 extends Sequence0 {

  private final A354794 mA = new A354794();
  private int mN = 0;
  private int mK = -1;

  @Override
  public Z next() {
    if (++mK > mN / 2) {
      ++mN;
      mK = 0;
    }
    Z sum = Z.ZERO;
    for (int j = 0; j <= mK; ++j) {
      sum = sum.signedAdd((j & 1) == 0, Functions.BINOMIAL.z(mN, j).multiply(mA.a(mN - j + 1, mK - j + 1)));
    }
    return sum.multiply(Functions.FACTORIAL.z(mK));
  }
}
