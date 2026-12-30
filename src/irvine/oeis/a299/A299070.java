package irvine.oeis.a299;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.a059.A059966;
import irvine.oeis.triangle.Triangle;

/**
 * A299070 Regular triangle T(n,k) is the number of compositions of n whose standard factorization into Lyndon words has k distinct factors.
 * @author Gregory Morse
 */
public class A299070 extends Triangle {

  private final A059966 mTypes = new A059966();
  private final List<Z> mCounts = new ArrayList<>();

  /** Construct the sequence. */
  public A299070() {
    setOffset(1);
  }

  @Override
  protected Z compute(final int n, final int k) {
    if (mCounts.size() <= n) {
      mCounts.add(mTypes.next());
    }
    // Logarithmic derivative in x of the product over weights i of
    // ((1 - (1-y)x^i)/(1-x^i))^A059966(i), marking distinct factors by y.
    Z sum = Z.ZERO;
    for (int i = 1; i <= n + 1; ++i) {
      Z part = Z.ZERO;
      for (int d = 1; i * d <= n + 1; ++d) {
        final int left = n + 1 - i * d;
        for (int j = Math.max(1, k + 1 - left); j <= Math.min(k + 1, d); ++j) {
          final Z t = j == k + 1 ? (left == 0 ? Z.ONE : Z.ZERO) : get(left - 1, k - j);
          if (!t.isZero()) {
            part = part.signedAdd((j & 1) != 0, t.multiply(Binomial.binomial(d, j)));
          }
        }
      }
      sum = sum.add(part.multiply(i).multiply(mCounts.get(i - 1)));
    }
    return sum.divide(n + 1);
  }
}
