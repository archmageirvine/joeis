package irvine.oeis.a297;

import irvine.math.z.Z;
import irvine.oeis.ConsecutiveWindowSums;
import irvine.oeis.Sequence1;

/**
 * A297199 a(n) = number of partitions of n into consecutive positive cubes.
 * @author Gregory Morse
 */
public class A297199 extends Sequence1 {

  private final ConsecutiveWindowSums mSums = new ConsecutiveWindowSums(n -> Z.valueOf(n).pow(3), 1, 1, 1);
  private long mN = 0;

  @Override
  public Z next() {
    return Z.valueOf(mSums.multiplicity(Z.valueOf(++mN)));
  }
}
