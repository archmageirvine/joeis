package irvine.oeis.a402;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A402698 allocated for Guillaume Lecomte.
 * @author Sean A. Irvine
 */
public class A402698 extends Sequence1 {

  private static final long[] SMALL = {1, 1, 3, 4, 5, 6, 10, 10};
  private long mN = 0;

  @Override
  public Z next() {
    if (++mN <= SMALL.length) {
      return Z.valueOf(SMALL[(int) (mN - 1)]);
    }
    return Z.ONE.shiftLeft((mN - 1) / 2).add(1);
  }
}
