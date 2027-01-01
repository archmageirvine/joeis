package irvine.oeis.a110;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A110417 For each k from 0 through n-1, take the largest value of C(n,r) that divides k! and sum k! / C(n,r) for all cases where C(n,r)&gt;1.
 * @author Gregory Morse
 */
public class A110417 extends Sequence1 {

  private int mN = 0;

  @Override
  public Z next() {
    ++mN;
    Z sum = Z.ZERO;
    for (int k = 0; k < mN; ++k) {
      final Z f = Functions.FACTORIAL.z(k);
      for (int r = mN / 2; r > 0; --r) {
        final Z b = Functions.BINOMIAL.z(mN, r);
        if (f.mod(b).isZero()) {
          sum = sum.add(f.divide(b));
          break;
        }
      }
    }
    return sum;
  }
}
