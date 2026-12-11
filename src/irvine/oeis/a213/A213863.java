package irvine.oeis.a213;

import java.util.ArrayList;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A213863 Number of words w where each letter of the n-ary alphabet occurs 3 times and for every prefix z of w we have #(z,a_i) = 0 or #(z,a_i) &gt;= #(z,a_j) for all j&gt;i and #(z,a_i) counts the occurrences of the i-th letter in z.
 * @author Gregory Morse
 */
public class A213863 extends Sequence0 {

  private final ArrayList<Z> mA = new ArrayList<>();
  private int mN = -1;

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    if (mN == 1) {
      mA.add(Z.ONE);
      return Z.ONE;
    }
    // Store prefix sums of the published b(n, m) triangle.
    final Z previousTotal = mA.get(mN - 2);
    Z sum = Z.ZERO;
    for (int k = 1; k < mN; ++k) {
      sum = sum.add(mA.get(k - 1).multiply(2L * mN + k - 2));
      mA.set(k - 1, sum);
    }
    sum = sum.add(previousTotal.multiply(3L * mN - 2));
    mA.add(sum);
    return sum;
  }
}
