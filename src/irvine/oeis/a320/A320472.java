package irvine.oeis.a320;

import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A320472 a(n) = round(x(n)), where (x(n),y(n)) are defined by the Chirikov "standard map" y(n) = y(n-1) + sin(x(n-1)), x(n) = x(n-1) + y(n), with x(0)=y(0)=1.
 * @author Gregory Morse
 */
public class A320472 extends Sequence0 {

  private final boolean mRound;
  private CR mX;
  private CR mY = CR.ONE;

  protected A320472(final boolean round) {
    mRound = round;
  }

  @Override
  public Z next() {
    if (mX == null) {
      mX = CR.ONE;
      return Z.ONE;
    }
    mY = mY.add(mX.sin());
    mX = mX.add(mY);
    return mRound ? mX.round() : mX.floor();
  }

  /** Construct the sequence. */
  public A320472() {
    this(true);
  }
}
