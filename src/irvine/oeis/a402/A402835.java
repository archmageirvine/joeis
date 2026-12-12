package irvine.oeis.a402;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;
import irvine.oeis.a001.A001223;

/**
 * A402835 Smallest k such that prime gap A001223(k) is a record, considering only k for which A402228(k) = 1.
 * @author Sean A. Irvine
 */
public class A402835 extends Sequence0 {

  private final Sequence mGaps = new A001223();
  private final Sequence mA = new A402228();
  private Z mRecord = Z.ZERO;
  private long mK = 0;

  @Override
  public Z next() {
    while (true) {
      ++mK;
      final Z g = mGaps.next();
      if (mA.next().isOne() && g.compareTo(mRecord) > 0) {
        mRecord = g;
        return Z.valueOf(mK);
      }
    }
  }
}
