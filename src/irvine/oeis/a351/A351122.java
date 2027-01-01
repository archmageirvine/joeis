package irvine.oeis.a351;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A351122 Irregular triangle read by rows in which row n lists the number of divisions by 2 after tripling steps in the Collatz 3x+1 trajectory of 2n+1 until it reaches 1.
 * @author Gregory Morse
 */
public class A351122 extends Sequence1 {

  private Z mStart = Z.ONE;
  private Z mX = Z.ONE;
  private final boolean mCumulative;
  private long mSum;

  protected A351122(final boolean cumulative) {
    mCumulative = cumulative;
  }

  /** Construct the sequence. */
  public A351122() {
    this(false);
  }

  @Override
  public Z next() {
    if (mX.isOne()) {
      mStart = mStart.add(2);
      mX = mStart;
      mSum = 0;
    }
    mX = Functions.COLLATZ.z(mX);
    final int h = mX.getLowestSetBit();
    mX = mX.shiftRight(h);
    mSum += h;
    return Z.valueOf(mCumulative ? mSum : h);
  }
}
