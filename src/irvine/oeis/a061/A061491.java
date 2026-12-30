package irvine.oeis.a061;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A061491 a(1) = 1, a(n) = least number such that the concatenation a(n)a(n-1)...a(1) is a cube.
 * @author Gregory Morse
 */
public class A061491 extends Sequence1 {

  private Z mRoot;
  private Z mCube;

  protected A061491(final Z root) {
    mRoot = root;
  }

  /** Construct the sequence. */
  public A061491() {
    this(Z.ONE);
  }

  @Override
  public Z next() {
    if (mCube == null) {
      mCube = mRoot.pow(3);
      return mCube;
    }
    final int k = mCube.toString().length();
    final Z mod = Z.TEN.pow(k);
    // Cubing permutes units modulo 5^k. Modulo 2^k, remove the
    // common power of 2 first, or require the cube to vanish.
    final int bits = Math.max((k + 2) / 3, k - 2 * mRoot.getLowestSetBit());
    mRoot = mRoot.add(mod.shiftRight(k - bits));
    mCube = mRoot.pow(3);
    return mCube.divide(mod);
  }
}
