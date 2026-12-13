package irvine.oeis.a322;

import irvine.math.z.Z;
import irvine.oeis.CoordinationTorus;
import irvine.oeis.triangle.Triangle;

/**
 * A322041 Triangle read by rows: let E denote the standard triangular 6-valent grid in the plane, regarded as a graph with the Eisenstein integers as vertices; row n gives the coordination sequence of the quotient graph E/nE.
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
