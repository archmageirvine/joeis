package irvine.oeis.base;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * Extrema obtained by splitting a binary expansion into a prefix and suffix.
 * @author Gregory Morse
 */
public class BinarySplitExtremum extends LambdaSequence {

  /** Function of the two parts to minimize or maximize. */
  protected enum Mode {
    OR, XOR, AND, SUM, PRODUCT, DIFFERENCE, MAX, MIN, SQUARE_SUM, SQUARE_DIFFERENCE
  }

  /**
   * Choose the function, using nonempty parts of 2*n+1 for the product.
   * @param mode function of the two parts
   */
  protected BinarySplitExtremum(final Mode mode) {
    super(mode == Mode.PRODUCT ? 1 : 0, n -> extremum(Z.valueOf(n), mode));
  }

  private static Z value(final Z x, final Z y, final Mode mode) {
    switch (mode) {
      case OR:
        return x.or(y);
      case XOR:
        return x.xor(y);
      case AND:
        return x.and(y);
      case SUM:
        return x.add(y);
      case PRODUCT:
        return x.multiply(y);
      case DIFFERENCE:
        return x.subtract(y).abs();
      case MAX:
        return x.max(y);
      case MIN:
        return x.min(y);
      case SQUARE_SUM:
        return x.square().add(y.square());
      default:
        return x.square().subtract(y.square()).abs();
    }
  }

  private static Z extremum(final Z n, final Mode mode) {
    final boolean product = mode == Mode.PRODUCT;
    final boolean maximize = mode == Mode.AND || mode == Mode.MIN;
    // The rightmost bit of 2*n+1 is already in the suffix for the product.
    Z x = n;
    Z y = product ? Z.ONE : Z.ZERO;
    Z digit = product ? Z.TWO : Z.ONE;
    Z best = value(x, y, mode);
    while (!x.isZero()) {
      if (x.isOdd()) {
        y = y.add(digit);
      }
      x = x.divide2();
      digit = digit.multiply2();
      if (!product || !x.isZero()) {
        final Z term = value(x, y, mode);
        best = maximize ? best.max(term) : best.min(term);
      }
    }
    return best;
  }
}
