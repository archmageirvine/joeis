package irvine.oeis.a129;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000796;

/**
 * A129956 L1 ('city-block') distances from the origin to a 2D pseudo-random walk based on the digits of Pi.
 * @author Gregory Morse
 */
public class A129956 extends Sequence1 {

  private final A000796 mPi = new A000796();
  private long mX;
  private long mY;

  @Override
  public Z next() {
    // Twice the coordinates, keeping half-unit steps integral.
    mX += 2 * mPi.next().longValue() - 9;
    mY += 2 * mPi.next().longValue() - 9;
    return Z.valueOf((Math.abs(mX) + Math.abs(mY)) / 2);
  }
}
