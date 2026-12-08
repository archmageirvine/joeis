package irvine.oeis;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a000.A000959;
import irvine.oeis.memory.MemorySequence;

/**
 * Rank and unrank in the lucky-number sieve.
 * @author Gregory Morse
 */
public final class LuckySieve {

  private final MemorySequence mLucky = MemorySequence.cache(1, new A000959());

  /**
   * Return the lucky number at the specified index.
   * @param n index, starting at 1
   * @return the lucky number
   */
  public Z lucky(final long n) {
    return mLucky.a(n);
  }

  private Z pivot(final int stage) {
    return stage == 1 ? Z.TWO : lucky(stage);
  }

  // The one-based index j among survivors occupied position
  // j + floor((j-1)/(p-1)) before crossing off multiples of p.
  private Z unrank(int stages, Z index) {
    while (stages > 0) {
      index = index.add(index.subtract(1).divide(pivot(stages--).subtract(1)));
    }
    return index;
  }

  /**
   * Retrieve the specified survivor immediately after a stage.
   * @param stage completed stages, starting at 0
   * @param column one-based rank among the survivors
   * @return the surviving number
   */
  public Z survivor(final int stage, final long column) {
    return unrank(stage, Z.valueOf(column));
  }

  /**
   * Retrieve a removal at a given stage.
   * @param stage stage, starting at 1
   * @param column one-based rank among the removals
   * @return the removed number
   */
  public Z removal(final int stage, final Z column) {
    return unrank(stage - 1, column.multiply(pivot(stage)));
  }

  /**
   * Retrieve a removal at a given stage.
   * @param stage stage, starting at 1
   * @param column one-based rank among the removals
   * @return the removed number
   */
  public Z removal(final int stage, final long column) {
    return removal(stage, Z.valueOf(column));
  }

  /**
   * Locate a number in the sieve.
   * @param n positive number to locate
   * @return stage and rank of removal, or lucky rank and zero for a survivor
   */
  public Z[] locate(Z n) {
    for (int stage = 1; ; ++stage) {
      final Z p = pivot(stage);
      if (n.compareTo(p) < 0) {
        return new Z[] {n, Z.ZERO};
      }
      final Z[] qr = n.divideAndRemainder(p);
      if (qr[1].isZero()) {
        return new Z[] {Z.valueOf(stage), qr[0]};
      }
      n = n.subtract(qr[0]);
    }
  }

  /**
   * Retrieve an entry of the lucky/unlucky array.
   * @param row lucky rank or deletion stage
   * @param column column, starting at 1
   * @return the entry
   */
  public Z entry(final int row, final long column) {
    return column == 1 ? lucky(row) : removal(row, column - 1);
  }

  /**
   * Retrieve an entry of the shifted lucky/unlucky array.
   * @param row row, starting at 1
   * @param column column, starting at 1
   * @return the entry
   */
  public Z shiftedEntry(final int row, final Z column) {
    return row == 1 ? column.multiply2() : column.isOne() ? lucky(row) : removal(row, column.subtract(1));
  }

  /**
   * Retrieve an entry of the shifted lucky/unlucky array.
   * @param row row, starting at 1
   * @param column column, starting at 1
   * @return the entry
   */
  public Z shiftedEntry(final int row, final long column) {
    return shiftedEntry(row, Z.valueOf(column));
  }

  /**
   * Locate an entry in the shifted lucky/unlucky array.
   * @param n positive number to locate
   * @return row and column; the initial 1 has column zero
   */
  public Z[] shiftedPosition(final Z n) {
    final Z[] rc = locate(n);
    if (!rc[0].isOne()) {
      rc[1] = rc[1].add(1);
    }
    return rc;
  }

  /**
   * Find the index of the cell in downward antidiagonal order.
   * @param offset index of the upper left entry
   * @param row row, starting at 1
   * @param column column, starting at 1
   * @return index of the cell
   */
  public static Z index(final int offset, final Z row, final Z column) {
    return Functions.TRIANGULAR.z(row.add(column).subtract(2)).add(row).add(offset - 1);
  }

  /**
   * Recover the cell at an index in downward antidiagonal order.
   * @param index zero-based index of the cell
   * @return row and column, starting at 1
   */
  public static Z[] cell(final Z index) {
    final Z diagonal = Functions.TRINV.z(index);
    final Z row = index.subtract(Functions.TRIANGULAR.z(diagonal)).add(1);
    return new Z[] {row, diagonal.add(2).subtract(row)};
  }

  /**
   * Read the shifted array by antidiagonals, with an initial 1.
   * @param n one-based index of the entry
   * @return the entry
   */
  public Z permutation(final Z n) {
    if (n.isOne()) {
      return Z.ONE;
    }
    final Z[] rc = cell(n.subtract(2));
    return shiftedEntry(rc[0].intValueExact(), rc[1]);
  }

  /**
   * Shift a number up or down by one row in the shifted array.
   * @param n input, either 1 or a number with a cell in the shifted array
   * @param displacement one row forward or backward
   * @return the entry at the same column in the destination row
   */
  public Z shift(final Z n, final int displacement) {
    if (n.isOne()) {
      return Z.ONE;
    }
    final Z[] rc = shiftedPosition(n);
    return shiftedEntry(Math.addExact(rc[0].intValueExact(), displacement), rc[1]);
  }

  /**
   * Convert a heap index to a label in the lucky-sieve tree.
   * @param n index (root at 1, with isolated label 1 at index 0)
   * @param mirrored whether doubling is used for the left child
   * @return the label
   */
  public Z tree(final long n, final boolean mirrored) {
    if (n == 0) {
      return Z.ONE;
    }
    Z label = Z.TWO;
    for (long bit = Long.highestOneBit(n) >>> 1; bit != 0; bit >>>= 1) {
      label = ((n & bit) == 0) == mirrored ? label.multiply2() : shift(label, 1);
    }
    return label;
  }

  /**
   * Locate the label in the lucky-sieve tree.
   * @param label positive label
   * @param mirrored whether doubling is used for the left child
   * @return the heap index
   */
  public Z treeIndex(Z label, final boolean mirrored) {
    Z index = Z.ZERO;
    int depth = 0;
    while (label.compareTo(Z.TWO) > 0) {
      final boolean doubled = label.isEven();
      if (doubled != mirrored) {
        index = index.setBit(depth);
      }
      label = doubled ? label.divide2() : shift(label, -1);
      ++depth;
    }
    return label.equals(Z.TWO) ? index.setBit(depth) : index;
  }
}
