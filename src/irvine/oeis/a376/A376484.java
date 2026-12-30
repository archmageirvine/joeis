package irvine.oeis.a376;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A376484 Array read by ascending antidiagonals: A(n,k)=4^k*Sum_{j=1..n} sin(2*j*Pi/(2*n+1))^(2*k).
 * @author Gregory Morse
 */
public class A376484 extends Sequence0 {

  private int mN = -1;
  private int mK = 0;

  @Override
  public Z next() {
    if (++mK > mN) {
      ++mN;
      mK = 0;
      return Z.valueOf(mN);
    }
    // Summing over the roots of unity retains only multiples of 2n+1.
    final int d = 2 * (mN - mK) + 1;
    Z sum = Binomial.binomial(2L * mK, mK).divide2();
    for (int j = d; j <= mK; j += d) {
      sum = sum.signedAdd((j & 1) == 0, Binomial.binomial(2L * mK, mK - j));
    }
    return sum.multiply(d);
  }
}
