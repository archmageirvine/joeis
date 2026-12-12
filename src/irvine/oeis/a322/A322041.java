package irvine.oeis.a322;

import irvine.math.z.Z;
import irvine.oeis.CoordinationTorus;
import irvine.oeis.triangle.Triangle;

/**
 * A322041
 * @author Gregory Morse
 */
public class A322041 extends Triangle {

  private int mWidth = 0;
  private long[] mShells;

  /** Construct the sequence. */
  public A322041() {
    super(1);
  }

  @Override
  protected Z compute(final int n, final int k) {
    if (mWidth != n + 1) {
      mWidth = n + 1;
      mShells = CoordinationTorus.triangular(mWidth);
    }
    return Z.valueOf(mShells[k]);
  }
}
