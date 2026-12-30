package irvine.oeis.a127;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A127370 a(1)=1. a(n) = number of positive integers &lt;= n and coprime to (Sum_{k=1..n-1} a(k)).
 * @author Gregory Morse
 */
public class A127370 extends Sequence1 {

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
    mPrevious += count;
    return Z.valueOf(count);
  }
}
