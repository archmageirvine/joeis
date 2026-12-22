package irvine.oeis.a195;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A195770 Positive integer a is repeated m times, where m is the number of 1-Pythagorean triples (a,b,c) satisfying a&lt;=b.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A195770 extends Sequence1 {

  private final int mLeg;
  private final long mNumerator;
  private final long mScale;
  private final Z mDiscriminant;
  private final boolean mPrimitive;
  private Z mA = Z.ZERO;
  private Z mProduct = Z.ZERO;
  private Z mD = Z.ZERO;

  /** Construct the sequence. */
  public A195770() {
    this(0, 1, 1, false);
  }

  /**
   * Construct the projection of the ordered triples with c^2 = a^2 + b^2 + (p/q)*a*b.
   * @param leg code for the leg: 0 = a, 1 = b, 2 = c
   * @param numerator numerator of k
   * @param denominator denominator of k
   * @param primitive whether the solution must be primitive
   */
  public A195770(final int leg, final int numerator, final int denominator, final boolean primitive) {
    mLeg = leg;
    mNumerator = numerator;
    mScale = 4L * denominator;
    mDiscriminant = Z.valueOf(mScale).multiply(denominator).subtract(mNumerator * mNumerator);
    mPrimitive = primitive;
    if (denominator <= 0 || mDiscriminant.isZero()) {
      throw new IllegalArgumentException("Expected q > 0 and |p| != 2*q");
    }
  }

  @Override
  public Z next() {
    while (true) {
      if (mD.isZero()) {
        mA = mA.add(1);
        mProduct = mA.square().multiply(mDiscriminant.abs());
        mD = mProduct.sqrt();
      }
      final Z d = mD;
      mD = mD.subtract(1);
      final Z[] dr = mProduct.divideAndRemainder(d);
      if (!dr[1].isZero()) {
        continue;
      }
      // With X=2*q*b+p*a and Y=2*q*c, (Y-X)*(Y+X)=(4*q^2-p^2)*a^2.
      // Valid triples have X,Y>0, so d=|Y-X| <= sqrt(|Y^2-X^2|).
      // Decreasing d increases b, giving the required lexicographic order.
      final Z signed = mDiscriminant.signum() > 0 ? d : d.negate();
      final Z[] br = dr[0].subtract(signed).subtract(mA.multiply(2 * mNumerator)).divideAndRemainder(Z.valueOf(mScale));
      final Z[] cr = dr[0].add(signed).divideAndRemainder(Z.valueOf(mScale));
      final Z b = br[0];
      final Z c = cr[0];
      if (br[1].isZero() && cr[1].isZero() && b.compareTo(mA) >= 0 && c.signum() > 0
        && (!mPrimitive || Functions.GCD.z(mA, b, c).isOne())) {
        return mLeg == 0 ? mA : mLeg == 1 ? b : c;
      }
    }
  }
}
