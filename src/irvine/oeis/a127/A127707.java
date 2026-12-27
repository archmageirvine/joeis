package irvine.oeis.a127;

import irvine.math.group.FiniteRingCounts;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A127707 Number of commutative rings with 1 containing n elements.
 * @author Gregory Morse
 */
public class A127707 extends Sequence1 {

  private int mN = 0;

  @Override
  public Z next() {
    return FiniteRingCounts.count(++mN, FiniteRingCounts.Type.COMMUTATIVE_UNITAL);
  }
}
