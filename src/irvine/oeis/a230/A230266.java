package irvine.oeis.a230;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A230266 Number of binary strings of length n that are "weak abelian squares".
 * @author Gregory Morse
 */
public class A230266 extends Sequence1 {

  private int mN = 0;

  @Override
  public Z next() {
    ++mN;
    Z sum = Z.ZERO;
    for (int k = 0; k <= mN; ++k) {
      final int g = Functions.GCD.i(mN, k);
      if (g > 1) {
        final int p = mN / g;
        final int q = k / g;
        // Split at the first proper prefix with the same density of ones.
        final Z[] first = new Z[g + 1];
        for (int i = 1; i <= g; ++i) {
          Z count = Binomial.binomial(p * i, q * i);
          for (int j = 1; j < i; ++j) {
            count = count.subtract(first[j].multiply(Binomial.binomial(p * (i - j), q * (i - j))));
          }
          first[i] = count;
        }
        sum = sum.add(Binomial.binomial(mN, k).subtract(first[g]));
      }
    }
    return sum;
  }
}
