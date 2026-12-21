package irvine.oeis.a375;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A375448 Expansion of the g.f. A(x) with the property that the sum of the first n coefficients in A(x/n)^n equals n^2 for n &gt;= 1.
 * @author Gregory Morse
 */
public class A375448 extends Sequence0 {

  private final List<Z> mA = new ArrayList<>();

  protected long target(final long n) {
    return n * n;
  }

  @Override
  public Z next() {
    final int n = mA.size() + 1;
    if (n == 1) {
      mA.add(Z.ONE);
      return Z.ONE;
    }
    // Compute B = A^n from A B' = n A' B, omitting the new term of A.
    // Horner evaluation clears the denominators introduced by x/n.
    final Z[] b = new Z[n];
    b[0] = Z.ONE;
    Z remainder = Z.valueOf(target(n) - 1);
    for (int k = 1; k < n; ++k) {
      Z sum = Z.ZERO;
      for (int j = 1; j <= k && j < n - 1; ++j) {
        sum = sum.add(mA.get(j).multiply(b[k - j]).multiply((n + 1L) * j - k));
      }
      b[k] = sum.divide(k);
      remainder = remainder.multiply(n).subtract(b[k]);
    }
    final Z result = remainder.divide(n);
    mA.add(result);
    return result;
  }
}
