package irvine.oeis.a052;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A052829 A simple grammar: partial sums of A052870.
 * @author Sean A. Irvine
 */
public class A052829 extends Sequence0 {

  private final A052870 mSeq = new A052870();
  private Z mSum = Z.ZERO;

  @Override
  public Z next() {
    final Z result = mSum;
    mSum = mSum.add(mSeq.next());
    return result;
  }
}
