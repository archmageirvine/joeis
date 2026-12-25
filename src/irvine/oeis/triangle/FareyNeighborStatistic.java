package irvine.oeis.triangle;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.a006.A006842;

/**
 * Sums a rational weight over neighboring denominators in a Farey row.
 * @author Gregory Morse
 */
public class FareyNeighborStatistic extends A006842 {
  private final int mMode;
  private final boolean mDenominator;

  /**
   * Choose the neighboring-denominator weight and output.
   * @param mode 0 for product, 1 for reciprocal of product times sum, 2 for reciprocal of sum, 3 for product over sum
   * @param denominator true for the reduced denominator instead of the numerator
   */
  protected FareyNeighborStatistic(final int mode, final boolean denominator) {
    mMode = mode;
    mDenominator = denominator;
  }

  @Override
  public Z next() {
    step();
    Q total = Q.ZERO;
    Z previous = mTerms.get(0).den();
    for (int k = 1; k < mTerms.size(); ++k) {
      final Z current = mTerms.get(k).den();
      final Z product = previous.multiply(current);
      final Z sum = previous.add(current);
      switch (mMode) {
        case 0:
          total = total.add(new Q(product));
          break;
        case 1:
          total = total.add(new Q(Z.ONE, product.multiply(sum)));
          break;
        case 2:
          total = total.add(new Q(Z.ONE, sum));
          break;
        default:
          total = total.add(new Q(product, sum));
          break;
      }
      previous = current;
    }
    return mDenominator ? total.den() : total.num();
  }
}
