package irvine.oeis.a268;

import java.util.Arrays;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A268667 Number of sequences with j copies of j for each j in {1,2,...,n} and longest increasing subsequence of length n.
 * @author Gregory Morse
 */
public class A268667 extends Sequence0 {

  private int mN = -1;
  private int mSize = 0;
  private Z[] mCoeffs = {Z.ONE};

  // Greedily matching 1,...,k in a word gives the multivariate g.f.
  // 1/(1-S) times the product of x_i/(1-S+x_i), where S is the sum of the x_i.
  // A letter of multiplicity m therefore contributes the exponential polynomial
  // sum_{i=0..m-1} (-1)^(m-1-i) x^i/i!. Accumulate the product in EGF coordinates.
  static void addProduct(final Z[] dest, final Z[] src, final int m) {
    for (int j = 0; j < src.length; ++j) {
      Z term = src[j];
      for (int i = 0; i < m; ++i) {
        dest[i + j] = ((m - i) & 1) == 1 ? dest[i + j].add(term) : dest[i + j].subtract(term);
        if (i + 1 < m) {
          term = term.multiply(i + j + 1).divide(i + 1);
        }
      }
    }
  }

  static Z count(final int n, final Z[] coeffs) {
    Z sum = Z.ZERO;
    for (int j = 0; j < coeffs.length; ++j) {
      sum = sum.add(coeffs[j].multiply(Binomial.binomial(n, j)));
    }
    return sum;
  }

  @Override
  public Z next() {
    if (++mN > 0) {
      mSize += mN;
      final Z[] t = new Z[mSize - mN + 1];
      Arrays.fill(t, Z.ZERO);
      addProduct(t, mCoeffs, mN);
      mCoeffs = t;
    }
    return count(mSize, mCoeffs);
  }
}
