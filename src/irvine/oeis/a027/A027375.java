package irvine.oeis.a027;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a000.A000740;

/**
 * A027375 Number of aperiodic binary strings of length n; also number of binary sequences with primitive period n.
 * @author Sean A. Irvine
 */
public class A027375 extends Sequence0 {

  private final A000740 mSource = new A000740();

  private boolean mFirst = true;

  @Override
  public Z next() {
    if (mFirst) {
      mFirst = false;
      return Z.ZERO;
    }
    return mSource.next().multiply2();
  }
}
