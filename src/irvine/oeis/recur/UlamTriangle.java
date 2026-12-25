package irvine.oeis.recur;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * Exact area or circumradius rounding for triangles with consecutive Ulam sides.
 * @author Gregory Morse
 */
public class UlamTriangle extends AbstractSequence {

  private final KSumUlam mUlam = new KSumUlam(2);
  private final boolean mRadius;
  private Z mA;
  private Z mB;

  /**
   * Construct the sequence.
   * @param offset first triple's index
   * @param radius select the ceiling of the circumradius instead of the floor of the area
   */
  protected UlamTriangle(final int offset, final boolean radius) {
    super(offset);
    mRadius = radius;
    for (int k = 1; k < offset; ++k) {
      mUlam.next();
    }
    mA = mUlam.next();
    mB = mUlam.next();
  }

  @Override
  public Z next() {
    final Z a = mA;
    final Z b = mB;
    final Z c = mUlam.next();
    mA = b;
    mB = c;
    final Z h = a.add(b).add(c).multiply(b.add(c).subtract(a))
      .multiply(a.add(c).subtract(b)).multiply(a.add(b).subtract(c));
    if (mRadius) {
      // R = abc / sqrt(h). Subtract one before dividing to get the strict lower integer.
      return a.multiply(b).multiply(c).square().subtract(1).divide(h).sqrt().add(1);
    }
    return h.sqrt().divide(4);
  }
}
