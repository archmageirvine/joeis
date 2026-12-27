package irvine.oeis.a216;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A216766 Numerators of partial sums of 1/A216765(n).
 * @author Gregory Morse
 */
public class A216766 extends Sequence1 {

  private final A216765 mPowers = new A216765();
  private Q mSum = Q.ZERO;

  protected Q nextSum() {
    mSum = mSum.add(new Q(Z.ONE, mPowers.next()));
    return mSum;
  }

  @Override
  public Z next() {
    return nextSum().num();
  }
}
