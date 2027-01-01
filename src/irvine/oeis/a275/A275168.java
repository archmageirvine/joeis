package irvine.oeis.a275;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A275168 Positive integers not of the form x^3 + 3*y^2 + z^2 with x,y,z nonnegative integers.
 * @author Gregory Morse
 */
public class A275168 extends Sequence1 {

  private final int mCoefficient;
  private boolean[] mRepresented = new boolean[1];
  private int mN = 0;

  protected A275168(final int coefficient) {
    mCoefficient = coefficient;
  }

  /** Construct the sequence. */
  public A275168() {
    this(3);
  }

  private void extend() {
    mRepresented = new boolean[Math.multiplyExact(2, mN)];
    for (long x = 0; x * x * x < mRepresented.length; ++x) {
      final long cube = x * x * x;
      for (long y = 0; cube + mCoefficient * y * y < mRepresented.length; ++y) {
        final long base = cube + mCoefficient * y * y;
        for (long z = 0; base + z * z < mRepresented.length; ++z) {
          mRepresented[(int) (base + z * z)] = true;
        }
      }
    }
  }

  @Override
  public Z next() {
    do {
      if (++mN == mRepresented.length) {
        extend();
      }
    } while (mRepresented[mN]);
    return Z.valueOf(mN);
  }
}
