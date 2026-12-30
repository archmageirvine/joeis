package irvine.oeis.a128;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A128331 a(1)=1. a(n) = number of positive numbers &lt;= n that are coprime to a(n-1).
 * @author Gregory Morse
 */
public class A128331 extends Sequence1 {

  private long mN = 0;
  private long mPrevious = 0;

  @Override
  public Z next() {
    ++mN;
    long count = 0;
    for (long k = 1; k <= mN; ++k) {
      if (Functions.GCD.l(k, mPrevious) == 1) {
        ++count;
      }
    }
    mPrevious = count;
    return Z.valueOf(count);
  }
}
