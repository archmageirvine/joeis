package irvine.oeis.a307;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.ConsecutiveWindowSums;
import irvine.oeis.Sequence1;

/**
 * A307666 Number of partitions of n into consecutive positive triangular numbers.
 * @author Gregory Morse
 */
public class A307666 extends Sequence1 {

  private final ConsecutiveWindowSums mSums = new ConsecutiveWindowSums(n -> Functions.TRIANGULAR.z(n), 1, 1, 1);
  private long mN = 0;

  @Override
  public Z next() {
    return Z.valueOf(mSums.multiplicity(Z.valueOf(++mN)));
  }
}
