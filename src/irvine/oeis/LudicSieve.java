package irvine.oeis;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;

/**
 * Rank and unrank in the rows of the ludic sieve.
 * @author Gregory Morse
 */
public final class LudicSieve {

  private final List<Long> mPivots = new ArrayList<>();

  /**
   * Return the first element in a row of removals.
   * @param row pass (starting at 1)
   * @return the ludic pivot
   */
  public Z pivot(final int row) {
    return Z.valueOf(ludic(row));
  }

  private long ludic(final int row) {
    while (mPivots.size() < row) {
      mPivots.add(unrank(mPivots.size(), Z.ZERO).longValueExact());
    }
    return mPivots.get(row - 1);
  }

  // A pass with pivot p removes positions 0,p,2p,... . Undo it by
  // inserting one deleted position before each group of p-1 survivors.
  private Z unrank(int passes, Z index) {
    if (index.bitLength() < Long.SIZE - 1) {
      long small = index.longValue();
      while (passes > 0 && small < Long.MAX_VALUE / 2) {
        small += 1 + small / (ludic(passes--) - 1);
      }
      if (passes == 0) {
        return Z.valueOf(small).add(2);
      }
      index = Z.valueOf(small);
    }
    while (passes > 0) {
      index = index.add(index.divide(pivot(passes--).subtract(1))).add(1);
    }
    return index.add(2);
  }

  /**
   * Return an element of the list immediately before the specified pass.
   * @param row pass (starting at 1)
   * @param column position in the list (starting at 1)
   * @return the survivor
   */
  public Z survivor(final int row, final long column) {
    return unrank(row - 1, Z.valueOf(column - 1));
  }

  /**
   * Return an element removed by the specified pass.
   * @param row pass (starting at 1)
   * @param column position among removals (starting at 1)
   * @return the removed number
   */
  public Z a(final int row, final Z column) {
    return unrank(row - 1, pivot(row).multiply(column.subtract(1)));
  }

  /**
   * Return an element removed by the specified pass.
   * @param row pass (starting at 1)
   * @param column position among removals (starting at 1)
   * @return the removed number
   */
  public Z a(final int row, final long column) {
    return a(row, Z.valueOf(column));
  }

  /**
   * Locate a positive integer in the ludic array.
   * @param n number to locate
   * @return its row and column (the initial 1 has row 0 and column 1)
   */
  public Z[] position(final Z n) {
    if (n.isOne()) {
      return new Z[] {Z.ZERO, Z.ONE};
    }
    if (n.bitLength() < Long.SIZE) {
      long index = n.longValue() - 2;
      for (int row = 1; ; ++row) {
        final long p = ludic(row);
        final long q = index / p;
        if (index % p == 0) {
          return new Z[] {Z.valueOf(row), Z.valueOf(q + 1)};
        }
        index -= q + 1;
      }
    }
    Z index = n.subtract(2);
    for (int row = 1; ; ++row) {
      final Z[] qr = index.divideAndRemainder(pivot(row));
      if (qr[1].isZero()) {
        return new Z[] {Z.valueOf(row), qr[0].add(1)};
      }
      index = index.subtract(qr[0]).subtract(1);
    }
  }

  /**
   * Return the pivot at the pass removing a positive integer.
   * @param n number to locate
   * @return the first entry in its row, or 1 for the initial 1
   */
  public Z first(final Z n) {
    return n.isOne() ? Z.ONE : pivot(position(n)[0].intValueExact());
  }

  /**
   * Shift an entry by a fixed number of rows, keeping its column.
   * @param n number to move
   * @param rows signed displacement
   * @return the corresponding entry
   */
  public Z shift(final Z n, final int rows) {
    if (n.isOne()) {
      return Z.ONE;
    }
    final Z[] rc = position(n);
    return a(Math.addExact(rc[0].intValueExact(), rows), rc[1]);
  }

  /**
   * Discard the smallest factor in the ludic factorization.
   * @param n number to factor
   * @param all whether to discard all copies of the factor
   * @return the remaining factorization encoded as an integer
   */
  public Z discard(final Z n, final boolean all) {
    final Z[] rc = position(n);
    final Z column = rc[1];
    return shift(all ? column.shiftRight(column.getLowestSetBit()) : column, rc[0].intValueExact() - 1);
  }

  /**
   * Count the factors in the ludic factorization.
   * @param n number to factor
   * @param distinct whether to count distinct factors
   * @return number of factors
   */
  public Z factorCount(Z n, final boolean distinct) {
    long count = 0;
    while (!n.isOne()) {
      final Z column = position(n)[1];
      final int exponent = column.getLowestSetBit();
      count += distinct ? 1 : exponent + 1L;
      // Row shifts preserve the remaining column exponents.
      n = column.shiftRight(exponent);
    }
    return Z.valueOf(count);
  }
}
