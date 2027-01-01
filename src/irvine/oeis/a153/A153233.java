package irvine.oeis.a153;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A153233 a(n) = sum_{i+j+k=n} (-1)^k*binomial(3*i+2*j+k,k) * (i/(2*j+i)) * binomial(2*j+i,j) *2^(i+j) * Catalan(i).
 * @author Gregory Morse
 */
public class A153233 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    Z sum = Z.ZERO;
    for (int i = 0; i <= mN; ++i) {
      for (int j = 0; j <= mN - i; ++j) {
        final int k = mN - i - j;
        final Z c = j == 0 ? Z.ONE : Functions.BINOMIAL.z(2L * j + i, j).multiply(i).divide(2L * j + i);
        sum = sum.signedAdd((k & 1) == 0, Functions.BINOMIAL.z(3L * i + 2L * j + k, k).multiply(c).multiply(Functions.CATALAN.z(i)).shiftLeft(i + j));
      }
    }
    return sum;
  }
}
