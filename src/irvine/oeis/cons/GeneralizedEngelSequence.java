package irvine.oeis.cons;

import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * Engel expansions with a real base or the harmonic sawtooth map.
 * @author Gregory Morse
 */
public class GeneralizedEngelSequence extends AbstractSequence {

  private final CR mBase;
  private final boolean mSawtooth;
  private CR mX;
  private int mOnes;
  private Z mFactor = Z.ONE;

  /**
   * Construct a base expansion with nonintegral successive quotients.
   * @param base expansion base
   * @param x signed starting value
   */
  protected GeneralizedEngelSequence(final CR base, final CR x) {
    super(0);
    mBase = base;
    mX = x;
    mSawtooth = false;
  }

  /**
   * Construct the modified expansion using the harmonic sawtooth map.
   * @param ones number of initial unit terms
   * @param x fractional part with nonintegral successive quotients
   */
  protected GeneralizedEngelSequence(final int ones, final CR x) {
    super(1);
    mBase = CR.ONE;
    mX = x;
    mOnes = ones;
    mSawtooth = true;
  }

  private static Z ceiling(final CR x) {
    // Refine until both endpoints of the dyadic enclosure agree.
    for (int bits = 32; ; bits *= 2) {
      final Z t = x.getApprox(-bits);
      final Z lo = t.abs().subtract(1).shiftRight(bits);
      if (t.abs().compareTo(1) > 0 && lo.equals(t.abs().add(1).shiftRight(bits))) {
        return t.signum() < 0 ? lo.negate() : lo.add(1);
      }
    }
  }

  @Override
  public Z next() {
    if (mOnes > 0) {
      --mOnes;
      return Z.ONE;
    }
    final Z k = ceiling(mBase.divide(mX));
    final Z result = mFactor.multiply(k.abs());
    mX = mX.divide(mBase).multiply(k).subtract(CR.ONE);
    if (mSawtooth) {
      mFactor = k.subtract(1);
      mX = mX.multiply(mFactor);
    }
    return result;
  }
}
