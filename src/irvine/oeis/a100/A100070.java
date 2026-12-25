package irvine.oeis.a100;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence2;

/**
 * A100070 Number of forests with two components in the complete bipartite graph K_{n,n}.
 * @author Gregory Morse
 */
public class A100070 extends Sequence2 {
  private int mN = 1;

  @Override
  public Z next() {
    final int n = ++mN;
    final Z[][] powers = new Z[n][n - 1];
    final Z[] choices = new Z[n];
    for (int i = 1; i < n; ++i) {
      final Z base = Z.valueOf(i);
      powers[i][0] = Z.ONE;
      for (int j = 1; j < n - 1; ++j) {
        powers[i][j] = powers[i][j - 1].multiply(base);
      }
      choices[i] = Binomial.binomial(n, i);
    }
    Z sum = Z.ZERO;
    for (int i = 1; i < n; ++i) {
      for (int j = 1; j < n; ++j) {
        final Z a = powers[i][j - 1].multiply(powers[j][i - 1]).multiply(choices[i]);
        final Z b = powers[n - i][n - j - 1].multiply(powers[n - j][n - i - 1]).multiply(choices[j]);
        sum = sum.add(a.multiply(b));
      }
    }
    return sum.divide2().add(Z.valueOf((long) n * (n - 1)).pow(n - 1).multiply2());
  }
}
