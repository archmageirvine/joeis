package irvine.oeis.a037;

import irvine.math.group.FiniteRingCounts;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A037291 Number of rings with 1 containing n elements.
 * @author Gregory Morse
 */
public class A037291 extends Sequence1 {

  private int mN = 0;

  @Override
  public Z next() {
    return FiniteRingCounts.count(++mN, FiniteRingCounts.Type.UNITAL);
  }
}
