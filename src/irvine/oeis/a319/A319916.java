package irvine.oeis.a319;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a001.A001055;

/**
 * A319916 Number of integer partitions of any number from 1 to n whose product of parts is n.
 * @author Gregory Morse
 */
public class A319916 extends Sequence0 {

  private final A001055 mPartitions = new A001055();
  private long mN = -1;

  @Override
  public Z next() {
    if (++mN <= 1) {
      return Z.valueOf(mN);
    }
    // A factorization of weight s may be padded with 0 through n-s ones.
    // Count each occurrence of d by removing one or more copies of d.
    Z sum = mPartitions.a(mN).multiply(mN + 1);
    for (final Z d : Jaguar.factor(mN).divisors()) {
      if (!d.equals(Z.ONE)) {
        final long k = d.longValueExact();
        for (long m = mN; m % k == 0; m /= k) {
          sum = sum.subtract(mPartitions.a(m / k).multiply(k));
        }
      }
    }
    return sum;
  }
}
