package irvine.oeis.triangle;

import java.util.function.BiFunction;

import irvine.math.z.Z;

/**
 * An unbounded square array read by decreasing column on each antidiagonal.
 * @author Gregory Morse
 */
public class SquareAntidiagonalArray extends LambdaArray {
  private final int mOrigin;
  private final BiFunction<Integer, Integer, Z> mEntries;

  /**
   * Construct the array with matching starting row and column.
   * @param offset first sequence index, also the first row and column
   * @param entries direct access to an entry given its row and column
   */
  protected SquareAntidiagonalArray(final int offset, final BiFunction<Integer, Integer, Z> entries) {
    super(offset, offset, offset, -1, entries);
    mOrigin = offset;
    mEntries = entries;
  }

  @Override
  public Z a(final long n, final long k) {
    return n < mOrigin || k < mOrigin ? Z.ZERO : mEntries.apply(Math.toIntExact(n), Math.toIntExact(k));
  }
}
