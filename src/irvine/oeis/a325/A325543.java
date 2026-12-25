package irvine.oeis.a325;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a109.A109129;

/**
 * A325543 Width (number of leaves) of the rooted tree with Matula-Goebel number n!.
 * @author Gregory Morse
 */
public class A325543 extends Sequence0 {

  private final A109129 mLeaves = new A109129();
  private Z mCount = Z.ZERO;
  private int mN = -1;

  @Override
  public Z next() {
    if (++mN > 0) {
      mCount = mCount.add(mLeaves.next());
    }
    return mN < 2 ? Z.ONE : mCount;
  }
}
