package irvine.oeis.a220;

import irvine.math.z.Z;
import irvine.oeis.ConsecutiveWindowSums;
import irvine.oeis.Sequence0;

/**
 * A220400 Number of ways to write n as sum of at least 2 consecutive odd positive integers.
 * @author Gregory Morse
 */
public class A220400 extends Sequence0 {

  private final ConsecutiveWindowSums mSums = new ConsecutiveWindowSums(n -> Z.valueOf(n).multiply2().subtract(1), 1, 2, 1);
  private long mN = -1;

  @Override
  public Z next() {
    return Z.valueOf(mSums.multiplicity(Z.valueOf(++mN)));
  }
}
