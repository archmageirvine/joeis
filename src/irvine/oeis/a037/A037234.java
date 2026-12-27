package irvine.oeis.a037;

import irvine.math.group.FiniteRingCounts;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A037234 a(n) = number of rings with n elements.
 * @author Gregory Morse
 */
public class A037234 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    return ++mN == 0 ? Z.ZERO : FiniteRingCounts.count(mN, FiniteRingCounts.Type.ALL);
  }
}
