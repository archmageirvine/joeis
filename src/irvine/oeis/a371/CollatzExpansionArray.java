package irvine.oeis.a371;

import java.util.function.IntFunction;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaArray;

/**
 * Upward antidiagonals of iterates from a family of odd starting values.
 * @author Gregory Morse
 */
public class CollatzExpansionArray extends LambdaArray {

  /** Quantity to extract from an odd trajectory. */
  protected enum Mode {
    VALUE, REDUCED, ODD_INDEX, LOG2, FLOOR_DIFFERENCE, XOR, XOR_WEIGHT, INTERVAL
  }

  /**
   * Construct the array with affine column seeds.
   * @param stride coefficient of the column index
   * @param shift constant added to the seed
   * @param mode extracted quantity
   */
  protected CollatzExpansionArray(final int stride, final int shift, final Mode mode) {
    this(k -> Z.valueOf((long) stride * k + shift), mode);
  }

  /**
   * Construct the array with specified column seeds.
   * @param seed initial value from the column index
   * @param mode extracted quantity
   */
  protected CollatzExpansionArray(final IntFunction<Z> seed, final Mode mode) {
    super(1, 1, 1, 1, (n, k) -> entry(n, seed.apply(k), mode));
  }

  private static Z entry(final int row, final Z seed, final Mode mode) {
    final CollatzBinaryExpansion orbit = new CollatzBinaryExpansion(seed);
    for (int n = 1; n < row; ++n) {
      orbit.advance();
    }
    switch (mode) {
      case REDUCED:
        return orbit.odd();
      case ODD_INDEX:
        return CollatzBinaryExpansion.reduce(orbit.odd()).add(5).divide(6);
      case LOG2:
        return orbit.log2();
      case FLOOR_DIFFERENCE:
        return orbit.floorDifference();
      case XOR:
        return orbit.xor();
      case XOR_WEIGHT:
        return orbit.xorWeight();
      case INTERVAL:
        return orbit.intervalAndAdvance();
      default:
        return orbit.value();
    }
  }
}
