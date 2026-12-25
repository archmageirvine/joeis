package irvine.oeis.a192;

import java.util.ArrayList;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A192482 a(n) = 2^n*C(n-1)-y(n), where y(n) = Sum_{i=1..n-1} (2^i*C(i-1)-y(i))*(2^(n-i)*C(n-i-1)-y(n-i)), y(0)=0, y(1)=1 and where C(i) is the i-th Catalan number.
 * @author Gregory Morse
 */
public class A192482 extends Sequence1 {

  private final ArrayList<Z> mTerms = new ArrayList<>();

  @Override
  public Z next() {
    final int n = mTerms.size() + 1;
    Z total = Z.ONE;
    if (n > 1) {
      Z convolution = Z.ZERO;
      for (int k = 1; k < n - k; ++k) {
        convolution = convolution.add(mTerms.get(k - 1).multiply(mTerms.get(n - k - 1)));
      }
      convolution = convolution.multiply2();
      if ((n & 1) == 0) {
        convolution = convolution.add(mTerms.get(n / 2 - 1).square());
      }
      total = Functions.CATALAN.z(n - 1).shiftLeft(n).subtract(convolution);
    }
    mTerms.add(total);
    return total;
  }
}
