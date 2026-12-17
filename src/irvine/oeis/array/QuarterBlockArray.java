package irvine.oeis.array;

import irvine.math.z.Z;
import irvine.oeis.BlockConstraintArray;

/**
 * One quarter of the number of rectangles satisfying a local block rule.
 * @author Gregory Morse
 */
public class QuarterBlockArray extends BlockConstraintArray {

  /**
   * Construct the array starting at the two by two square.
   * @param alphabet number of colors
   * @param rule local statistic
   * @param values allowed values of the statistic
   */
  public QuarterBlockArray(final int alphabet, final Rule rule, final int... values) {
    super(1, 2, 2, alphabet, rule, false, true, values);
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    final Z[] qr = super.matrixElement(n, k).divideAndRemainder(Z.FOUR);
    if (!qr[1].isZero()) {
      throw new ArithmeticException();
    }
    return qr[0];
  }
}
