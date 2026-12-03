package irvine.oeis.triangle;

import java.util.function.BiFunction;
import java.util.function.Function;

import irvine.math.z.Z;

/**
 * A zero-based rectangular array read by increasing column on each antidiagonal.
 * @author Gregory Morse
 */
public class RectangularArray extends LambdaArray {

  private final BiFunction<Integer, Integer, Z> mEntries;

  /**
   * Construct the array.
   * @param entries direct access to an entry given its row and column
   */
  protected RectangularArray(final BiFunction<Integer, Integer, Z> entries) {
    super(0, 0, 0, 1, entries);
    mEntries = entries;
  }

  @Override
  public Z a(final long n, final long k) {
    return n < 0 || k < 0 ? Z.ZERO : mEntries.apply(Math.toIntExact(n), Math.toIntExact(k));
  }

  /**
   * Select the given row.
   * @param n row
   * @return the row as an indexed function
   */
  public Function<Long, Z> row(final int n) {
    return k -> a(n, k);
  }

  /**
   * Select the given column.
   * @param k column
   * @return the column as an indexed function
   */
  public Function<Long, Z> column(final int k) {
    return n -> a(n, k);
  }

  /**
   * Select a diagonal.
   * @param dr the initial row
   * @param dc the initial column
   * @return the diagonal as an indexed function
   */
  public Function<Long, Z> diagonal(final int dr, final int dc) {
    return n -> a(Math.addExact(n, dr), Math.addExact(n, dc));
  }

  /**
   * Sum the antidiagonal with row and column indices adding to n.
   * @param n index
   * @return the antidiagonal sum
   */
  public Z antidiagonalSum(final long n) {
    Z sum = Z.ZERO;
    for (long r = 0; r <= n; ++r) {
      sum = sum.add(a(r, n - r));
    }
    return sum;
  }
}
