package irvine.oeis.a400;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A400387 allocated for Mar\u00eda F. S\u00e1nchez S\u00e1nchez.
 * @author Sean A. Irvine
 */
public class A400387 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    if (++mN == 1) {
      return Z.TWO;
    }
    return (mN & 1) == 0 ? Z.TWO.pow(mN / 2 + 1).divide(3) : Z.TWO.pow((mN + 1) / 2).add(2).divide(3);
  }
}
