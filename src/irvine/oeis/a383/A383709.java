package irvine.oeis.a383;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A383709 Number of integer partitions of n with distinct multiplicities (Wilf) and distinct 0-appended differences.
 * @author Gregory Morse
 */
public class A383709 extends Sequence0 {

  private long mN = -1;

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    // At most one zero difference: a singleton, an equal pair, or a repeated
    // part d and a singleton n-2d. Exclude equal parts and equal positive gaps.
    return Z.valueOf(1 + mN / 2 - (mN % 3 == 0 ? 1 : 0) - (mN % 4 == 0 ? 1 : 0) - (mN % 5 == 0 ? 1 : 0));
  }
}
