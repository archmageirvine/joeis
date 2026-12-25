package irvine.oeis.triangle;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiFunction;

import irvine.math.cr.CR;
import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Coordinates and row restrictions of the one-based Wythoff array.
 * @author Gregory Morse
 */
public final class WythoffRows {

  private final List<Long> mPrimitive = new ArrayList<>();
  private final List<Long> mNotAllEven = new ArrayList<>();
  private long mScanned;

  private static Z beatty(final Z row) {
    return CR.PHI.multiply(row).floor();
  }

  private static Z value(final Z row, final long column) {
    return Functions.FIBONACCI.z(column + 1).multiply(beatty(row))
      .add(Functions.FIBONACCI.z(column).multiply(row.subtract(1)));
  }

  /**
   * Retrieve the array entry, with zero padding above and to the left.
   * @param row one-based row
   * @param column one-based column
   * @return Wythoff array value
   */
  public static Z value(final long row, final long column) {
    return row <= 0 || column <= 0 ? Z.ZERO : value(Z.valueOf(row), column);
  }

  /**
   * Greatest common divisor of the entries of a row.
   * @param row one-based row
   * @return greatest common divisor
   */
  public static Z rowGcd(final long row) {
    return rowGcd(Z.valueOf(row));
  }

  /**
   * Greatest common divisor of the entries of a row.
   * @param row one-based row
   * @return greatest common divisor
   */
  public static Z rowGcd(final Z row) {
    return beatty(row).gcd(row.subtract(1));
  }

  private static Z lastRow(final long column, final Z limit) {
    Z lo = Z.ZERO;
    Z hi = limit.divide(Functions.FIBONACCI.z(column + 1)).add(1);
    while (hi.subtract(lo).compareTo(Z.ONE) > 0) {
      final Z mid = lo.add(hi).divide2();
      if (value(mid, column).compareTo(limit) <= 0) {
        lo = mid;
      } else {
        hi = mid;
      }
    }
    return lo;
  }

  /**
   * Find the unique position of a positive integer in the Wythoff array.
   * @param term integer to locate
   * @return one-based row and column
   */
  public static Z[] position(final Z term) {
    for (long column = 1; value(1, column).compareTo(term) <= 0; ++column) {
      final Z row = lastRow(column, term);
      if (row.signum() > 0 && value(row, column).equals(term)) {
        return new Z[] {row, Z.valueOf(column)};
      }
    }
    throw new IllegalArgumentException("Expected a positive Wythoff entry");
  }

  private void scan() {
    ++mScanned;
    final Z gcd = rowGcd(mScanned);
    if (gcd.isOne()) {
      mPrimitive.add(mScanned);
    }
    if (gcd.isOdd()) {
      mNotAllEven.add(mScanned);
    }
  }

  /**
   * Entry of the array restricted to primitive rows.
   * @param row one-based index in the restricted array
   * @param column one-based column
   * @return entry
   */
  public Z primitive(final long row, final long column) {
    while (mPrimitive.size() < row) {
      scan();
    }
    return value(mPrimitive.get(Math.toIntExact(row - 1)), column);
  }

  /**
   * Filter each row by parity, omitting rows with no eligible entries.
   * @param row one-based index in the filtered array
   * @param column one-based index in the filtered row
   * @param odd desired parity
   * @return halved entry, rounded up in the odd case
   */
  public Z parity(final long row, final long column, final boolean odd) {
    if (odd) {
      while (mNotAllEven.size() < row) {
        scan();
      }
    }
    final long r = odd ? mNotAllEven.get(Math.toIntExact(row - 1)) : row;
    if (!odd && rowGcd(r).isEven()) {
      return value(r, column).divide2();
    }
    // A nonzero pair modulo 2 has period three: two odd entries and one even entry.
    final int count = odd ? 2 : 1;
    int index = (int) ((column - 1) % count);
    for (int k = 1; k <= 3; ++k) {
      if (value(r, k).isOdd() == odd && index-- == 0) {
        return value(r, k + 3 * ((column - 1) / count)).add(odd ? 1 : 0).divide2();
      }
    }
    throw new IllegalStateException();
  }

  /**
   * Square array read by falling antidiagonals, with unrestricted direct lookup.
   * @author Gregory Morse
   */
  public static class Array extends LambdaArray {
    private final BiFunction<Long, Long, Z> mValue;

    /**
     * Construct an array with one-based coordinates.
     * @param value rule for an array entry
     */
    protected Array(final BiFunction<Long, Long, Z> value) {
      super(1, 1, 1, -1, (n, k) -> value.apply(n.longValue(), k.longValue()));
      mValue = value;
    }

    @Override
    public Z a(final long n, final long k) {
      return n <= 0 || k <= 0 ? Z.ZERO : mValue.apply(n, k);
    }
  }
}
