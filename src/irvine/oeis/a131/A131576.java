package irvine.oeis.a131;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A131576 Number of ways to represent n as a sum of an even number of consecutive integers.
 * @author Gregory Morse
 */
public class A131576 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    ++mN;
    long count = 0;
    for (long k = 1; k * (2 * k + 1) <= mN; ++k) {
      if (mN % k == 0 && ((mN / k) & 1) != 0) {
        ++count;
      }
    }
    return Z.valueOf(count);
  }
}
