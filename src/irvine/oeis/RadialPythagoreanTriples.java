package irvine.oeis;

import java.util.function.Function;

import irvine.math.z.Z;

/**
 * Primitive Pythagorean triples with integral ratio <code>r = (b+c)/a</code>.
 * @author Gregory Morse
 */
public class RadialPythagoreanTriples extends AbstractSequence {

  private final Function<Long, Z> mRatio;
  private long mN;
  private int mColumn = 0;
  private Z mB;
  private Z mC;

  /**
   * Construct the table.
   * @param offset initial row index
   * @param ratio ratio as a function of the row index
   */
  protected RadialPythagoreanTriples(final int offset, final Function<Long, Z> ratio) {
    super(offset);
    mN = offset;
    mRatio = ratio;
  }

  @Override
  public Z next() {
    if (mColumn == 0) {
      // Divide (2r, r^2 - 1, r^2 + 1) by its common factor.
      final Z r = mRatio.apply(mN++);
      final Z s = r.square();
      final int gcd = r.isEven() ? 1 : 2;
      mB = s.subtract(1).divide(gcd);
      mC = s.add(1).divide(gcd);
      mColumn = 1;
      return r.multiply2().divide(gcd);
    } else if (mColumn == 1) {
      mColumn = 2;
      return mB;
    } else {
      mColumn = 0;
      return mC;
    }
  }
}
