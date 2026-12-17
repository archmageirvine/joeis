package irvine.oeis.a403;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;
import irvine.oeis.a098.A098777;

/**
 * A403049 Number of permutations of 1,...,n with an even number of nonempty contiguous blocks (singletons included) whose smallest element is at one end of the block.
 * @author Sean A. Irvine
 */
public class A403049 extends Sequence0 {

  private final Sequence mA = new A098777();
  private Z mF = Z.ONE;
  private long mN = -1;

  @Override
  public Z next() {
    if (++mN > 1) {
      mF = mF.multiply(mN);
    }
    return mF.add(mA.next()).divide2();
  }
}
