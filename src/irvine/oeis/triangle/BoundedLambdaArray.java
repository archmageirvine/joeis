package irvine.oeis.triangle;

import java.util.function.BiFunction;

import irvine.math.z.Z;

/**
 * An array read by antidiagonals with independent row and column offsets.
 * @author Gregory Morse
 */
public abstract class BoundedLambdaArray extends LambdaArray {

  private final int mFirstRow;
  private final int mFirstColumn;
  private final BiFunction<Integer, Integer, Z> mElement;

  /**
   * Construct an array with the specified corner.
   * @param offset flat sequence offset
   * @param firstRow first row index
   * @param firstColumn first column index
   * @param direction direction along each antidiagonal
   * @param element expression for a valid coordinate
   */
  protected BoundedLambdaArray(final int offset, final int firstRow, final int firstColumn, final int direction,
                               final BiFunction<Integer, Integer, Z> element) {
    super(offset, 0, 0, direction, (r, c) -> element.apply(Math.addExact(r, firstRow), Math.addExact(c, firstColumn)));
    mFirstRow = firstRow;
    mFirstColumn = firstColumn;
    mElement = element;
  }

  @Override
  public Z a(final long n, final long k) {
    return n < mFirstRow || k < mFirstColumn ? Z.ZERO : mElement.apply(Math.toIntExact(n), Math.toIntExact(k));
  }
}
