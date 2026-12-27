package irvine.oeis.a037;

import irvine.math.group.FiniteRingCounts;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A037289 Number of commutative rings with n elements.
 * @author Gregory Morse
 */
public class A037289 extends Sequence1 {

  private int mN = 0;

  @Override
  public Z next() {
    return FiniteRingCounts.count(++mN, FiniteRingCounts.Type.COMMUTATIVE);
  }
}
