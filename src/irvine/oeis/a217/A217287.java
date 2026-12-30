package irvine.oeis.a217;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A217287 Length of chain of consecutive integers starting with n, where each new integer in the chain has a prime factor which no previous member in the chain has.
 * @author Gregory Morse
 */
public class A217287 extends Sequence1 {

  private long mN;
  private long mEnd = 1;

  @Override
  public Z next() {
    // The first excluded m has gpf(m) <= m - n. Increasing n cannot
    // restore an earlier candidate, so continue at the previous endpoint.
    ++mN;
    while (Functions.GPF.l(mEnd) > mEnd - mN) {
      ++mEnd;
    }
    return Z.valueOf(mEnd - mN);
  }
}
