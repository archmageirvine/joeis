package irvine.oeis.a322;

import irvine.math.z.Z;
import irvine.oeis.CoordinationTorus;
import irvine.oeis.Sequence0;

/**
 * A322038 Irregular triangle read by rows: for n &gt;= 0, row n gives the coordination sequence for the tiling of a flat torus by a square grid with n points along each circuit.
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
