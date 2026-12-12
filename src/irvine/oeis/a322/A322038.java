package irvine.oeis.a322;

import irvine.math.z.Z;
import irvine.oeis.CoordinationTorus;
import irvine.oeis.Sequence0;

/**
 * A322038
 * @author Gregory Morse
 */
public class A322038 extends Sequence0 {

  private int mN = -1;
  private long[] mRow = {};
  private int mK;

  @Override
  public Z next() {
    if (mK == mRow.length) {
      mRow = CoordinationTorus.square(++mN);
      mK = 0;
    }
    return Z.valueOf(mRow[mK++]);
  }
}
