package irvine.oeis.a274;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A274190
 * @author Gregory Morse
 */
public class A274190 extends Triangle {

  private final int mFactor;

  /** Construct the sequence. */
  public A274190() {
    this(2);
  }

  /**
   * Construct the triangle.
   * @param factor column multiplier
   */
  protected A274190(final int factor) {
    mFactor = factor;
  }

  @Override
  protected Z compute(final int n, final int k) {
    return k == 0 ? Z.ONE : get(n - 1, k - 1).add(get(n - 1, mFactor * k));
  }
}
