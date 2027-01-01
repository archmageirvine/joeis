package irvine.oeis.a096;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A096775 Least common multiple of first n partition numbers (A000041).
 * @author Gregory Morse
 */
public class A096775 extends Sequence1 {

  private Z mLcm = Z.ONE;
  private int mN;

  @Override
  public Z next() {
    mLcm = mLcm.lcm(Functions.PARTITIONS.z(++mN));
    return mLcm;
  }
}
