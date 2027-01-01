package irvine.oeis.a301;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A301468 a(n) = Sum_{k&gt;=0} binomial(k^4, n)/2^(k+1).
 * @author Gregory Morse
 */
public class A301468 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    // The geometric average of each binomial basis polynomial is one.
    final Z[] row = new Z[4 * mN + 1];
    for (int k = 0; k < row.length; ++k) {
      row[k] = Binomial.binomial(Z.valueOf(k).pow(4), mN);
    }
    Z sum = Z.ZERO;
    for (int end = row.length; end > 0; --end) {
      sum = sum.add(row[0]);
      for (int j = 1; j < end; ++j) {
        row[j - 1] = row[j].subtract(row[j - 1]);
      }
    }
    return sum;
  }
}
