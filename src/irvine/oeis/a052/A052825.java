package irvine.oeis.a052;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a008.A008965;

/**
 * A052825 A simple grammar: partial sums of A008965.
 * @author Sean A. Irvine
 */
public class A052825 extends Sequence0 {

  private final A008965 mSeq = new A008965();
  private Z mSum = null;

  @Override
  public Z next() {
    if (mSum == null) {
      mSum = Z.ZERO;
      return Z.ZERO;
    }
    final Z result = mSum;
    mSum = mSum.add(mSeq.next());
    return result;
  }
}
