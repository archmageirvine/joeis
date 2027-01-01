package irvine.oeis.a128;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A128649 Numbers m such that A128646(m) = A128648(m).
 * @author Gregory Morse
 */
public class A128649 extends Sequence1 {

  private int mN = 0;
  private Q mSum = Q.ZERO;
  private Q mAlternating = Q.ZERO;

  @Override
  public Z next() {
    do {
      final Q term = new Q(Z.ONE, Functions.PRIME.z(++mN).subtract(1));
      mSum = mSum.add(term);
      mAlternating = (mN & 1) == 1 ? mAlternating.add(term) : mAlternating.subtract(term);
    } while (!mSum.den().equals(mAlternating.den()));
    return Z.valueOf(mN);
  }
}
