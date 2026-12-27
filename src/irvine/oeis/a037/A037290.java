package irvine.oeis.a037;

import irvine.math.group.FiniteRingCounts;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A037290 Number of self-converse rings (isomorphic to inverse) with n elements.
 * @author Gregory Morse
 */
public class A037290 extends Sequence1 {

  private int mN = 0;

  @Override
  public Z next() {
    return FiniteRingCounts.count(++mN, FiniteRingCounts.Type.SELF_CONVERSE);
  }
}
