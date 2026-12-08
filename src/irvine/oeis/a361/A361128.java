package irvine.oeis.a361;

import irvine.math.z.Z;
import irvine.oeis.Sequence2;
import irvine.oeis.a360.A360519;

/**
 * A361128 Let b = A360519; let Lg = gcd(b(n-1),b(n)), Rg = gcd(b(n),b(n+1)); let L(n) = prod_{primes p|Lg} p-part of b(n), R(n) = prod_{primes p|Rg} p-part of b(n), M(n) = b(n)/(L(n)*R(n)); sequence gives L(n).
 * @author Gregory Morse
 */
public class A361128 extends Sequence2 {

  private final A360519 mA = new A360519();
  private final int mPart;
  private Z mLeft = mA.next();
  private Z mCenter = mA.next();

  /** Construct the sequence. */
  public A361128() {
    this(-1);
  }

  /**
   * Construct the left, middle, or right part.
   * @param part -1, 0, or 1
   */
  protected A361128(final int part) {
    mPart = part;
  }

  private static Z supportedPart(final Z n, final Z support) {
    Z remaining = n;
    Z d;
    while (!(d = remaining.gcd(support)).isOne()) {
      remaining = remaining.divide(d);
    }
    return n.divide(remaining);
  }

  @Override
  public Z next() {
    final Z left = mLeft;
    final Z center = mCenter;
    mLeft = center;
    mCenter = mA.next();
    if (mPart < 0) {
      return supportedPart(center, left);
    }
    final Z right = supportedPart(center, mCenter);
    return mPart > 0 ? right : center.divide(right.multiply(supportedPart(center, left)));
  }
}
