package irvine.oeis.a246;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A246498 Numerator of the harmonic mean of the first n squares.
 * @author Gregory Morse
 */
public class A246498 extends Sequence1 {

  private long mN;
  private Q mSum = Q.ZERO;

  @Override
  public Z next() {
    ++mN;
    mSum = mSum.add(new Q(Z.ONE, Z.valueOf(mN).square()));
    return new Q(mN).divide(mSum).num();
  }
}
