package irvine.oeis.a326;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a001.A001055;

/**
 * A326152 Number of integer partitions of n whose product of parts is 2 * n.
 * @author Gregory Morse
 */
public class A326152 extends Sequence0 {

  private final A001055 mPartitions = new A001055();
  private long mN = -1;

  @Override
  public Z next() {
    // Pad a factorization of 2n with ones. For n >= 8, except for
    // (2n) and (2,n), the factors can be grouped into a,b >= 3.
    // Grouping never decreases the sum and (a-2)(b-2) >= 4, so
    // the original sum is at most a+b <= ab/2 = n.
    return ++mN < 8 ? Z.ZERO : mPartitions.a(2 * mN).subtract(2);
  }
}
