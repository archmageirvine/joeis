package irvine.oeis.a402;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A402759 Number of maximal runs of consecutive nonzero entries in row n of Pascal's triangle read modulo 3.
 * @author Sean A. Irvine
 */
public class A402759 extends Sequence0 {

  private long mN = -1;

  @Override
  public Z next() {
    ++mN;
    long max = 0;
    long maxCount = 0;
    long cnt = 0;
    for (long k = 0; k <= mN; ++k) {
      final long v = Binomial.binomial(mN, k, 3);
      if (v == 0) {
        if (cnt >= max) {
          if (cnt > max) {
            maxCount = 1;
            max = cnt;
          } else {
            ++maxCount;
          }
        }
        cnt = 0;
      } else {
        ++cnt;
      }
    }
    if (cnt >= max) {
      if (cnt > max) {
        maxCount = 1;
      } else {
        ++maxCount;
      }
    }
    return Z.valueOf(maxCount);
  }
}
