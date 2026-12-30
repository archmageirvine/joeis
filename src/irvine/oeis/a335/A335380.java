package irvine.oeis.a335;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A335380 a(n) is the X-coordinate of the n-th point of the Kochawave curve; sequence A335381 gives Y-coordinates.
 * @author Gregory Morse
 */
public class A335380 extends Sequence0 {

  private final boolean mY;
  private long mN;
  private Z mPosition = Z.ZERO;

  /**
   * Construct the coordinate sequence.
   * @param y use the second coordinate
   */
  protected A335380(final boolean y) {
    mY = y;
  }

  /** Construct the sequence. */
  public A335380() {
    this(false);
  }

  @Override
  public Z next() {
    final Z result = mPosition;
    // In the basis 1, w = exp(i*Pi/3), each digit selects a multiplier
    // from 1, 1+w, -w, 1. Use w^2 = w-1.
    Z x = Z.ONE;
    Z y = Z.ZERO;
    for (long j = mN++; j != 0; j >>>= 2) {
      final Z t = x;
      if ((j & 3) == 1) {
        x = x.subtract(y);
        y = t.add(y.multiply2());
      } else if ((j & 3) == 2) {
        x = y;
        y = t.add(y).negate();
      }
    }
    mPosition = result.add(mY ? y : x);
    return result;
  }
}
