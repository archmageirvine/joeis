package irvine.oeis.a317;

import irvine.math.z.Z;
import irvine.oeis.a004.A004481;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A317205 Sprague-Grundy values for Wythoff's game.
 * @author Gregory Morse
 */
public class A317205 extends BaseTriangle {

  private final A004481 mGame = new A004481();

  /** Construct the sequence. */
  public A317205() {
    super(0, 0, 0);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return mGame.wytQueens(Z.valueOf(n), Z.valueOf(k));
  }
}
