package irvine.oeis.a378;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A378113 Number of n-tuples (p_1, p_2, ..., p_n) of Dyck paths of semilength n, such that each p_i is never below p_{i-1} and the upper path p_n only touches the x-axis at its endpoints.
 * @author Gregory Morse
 */
public class A378113 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    final Z[] all = new Z[++mN + 1];
    final Z[] first = new Z[mN + 1];
    all[0] = Z.ONE;
    first[0] = Z.ONE;
    for (int j = 1; j <= mN; ++j) {
      // Ratio of consecutive Catalan Hankel determinants at fixed order mN.
      all[j] = all[j - 1].multiply(Binomial.binomial(2L * (mN + j - 1), j - 1)).divide(Binomial.binomial(2L * (j - 1), j - 1));
      first[j] = all[j];
      for (int i = 1; i < j; ++i) {
        first[j] = first[j].subtract(first[i].multiply(all[j - i]));
      }
    }
    return first[mN];
  }
}
