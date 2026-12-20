package irvine.oeis.a382;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a001.A001318;

/**
 * A382454 Number of solutions winning the Tchoukaillon game with n seeds and 2n pits.
 * @author Sean A. Irvine
 */
public class A382454 extends Sequence0 {

  private long mN = -1;

  @Override
  public Z next() {
    ++mN;
    // Through degree n the numerator of the Mahonian product is Euler's product.
    final A001318 pentagonal = new A001318();
    Z sum = Z.ZERO;
    int index = 0;
    for (long k = pentagonal.next().longValueExact(); k <= mN; k = pentagonal.next().longValueExact()) {
      sum = sum.signedAdd((++index & 2) == 0, Binomial.binomial(3 * mN - k, mN - k));
    }
    return sum;
  }
}
