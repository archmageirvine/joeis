package irvine.oeis.a347;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A347500 Number of dominating sets in the n-Apollonian network.
 * @author Gregory Morse
 */
public class A347500 extends Sequence1 {

  private final boolean mConnected;
  private final boolean mDominating;
  private boolean mTotalCorrection;
  // Counts with 0, 1, 2 or 3 specified outer vertices selected.
  private Z mA;
  private Z mB = Z.TWO;
  private Z mC = Z.TWO;
  private Z mD = Z.TWO;

  protected A347500(final boolean connected, final boolean dominating, final boolean total) {
    mConnected = connected;
    mDominating = dominating;
    mTotalCorrection = total;
    mA = total ? Z.ZERO : Z.ONE;
  }

  /** Construct the sequence. */
  public A347500() {
    this(false, true, false);
  }

  @Override
  public Z next() {
    final Z result = mA.add(mB.add(mC).multiply(3)).add(mD).subtract(mTotalCorrection ? 3 : 0);
    // Split at the center into three smaller triangular faces.
    final Z empty = mConnected ? (mDominating ? Z.ZERO : mA.multiply(3)) : mA.pow(3);
    final Z single = mConnected ? (mDominating ? Z.ZERO : Z.ONE) : mA;
    final Z a = empty.add(mB.pow(3)).subtract(mTotalCorrection ? 1 : 0);
    final Z b = mB.square().multiply(single).add(mC.square().multiply(mB));
    final Z c = mB.square().multiply(mC).add(mC.square().multiply(mD));
    mD = mC.pow(3).add(mD.pow(3));
    mA = a;
    mB = b;
    mC = c;
    mTotalCorrection = false;
    return result;
  }
}
