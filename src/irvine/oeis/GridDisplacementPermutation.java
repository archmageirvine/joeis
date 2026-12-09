package irvine.oeis;

import java.math.BigInteger;
import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;

/**
 * Counts permutations of a rectangle with prescribed cell displacements.
 * @author Gregory Morse
 */
public class GridDisplacementPermutation extends AbstractSequence {

  private final Transfer mTransfer;
  private int mLength;

  /**
   * Count permutations of successive rectangles with a fixed breadth.
   * @param offset sequence offset
   * @param breadth fixed dimension
   * @param length initial varying dimension
   * @param transpose whether the fixed dimension is the number of columns
   * @param moves allowed (row, column) displacements
   */
  protected GridDisplacementPermutation(final int offset, final int breadth, final int length, final boolean transpose, final int[]... moves) {
    super(offset);
    mTransfer = new Transfer(breadth, transpose, moves);
    mLength = length;
  }

  private static final class Transfer {
    private final BigInteger mBoundary;
    private final BigInteger[] mAllowed;
    private Map<BigInteger, Z> mStates;
    private int mColumns = 0;

    private Transfer(final int rows, final boolean transpose, final int[][] moves) {
      int left = 0;
      for (final int[] move : moves) {
        final int dr = move[transpose ? 1 : 0];
        final int dc = move[transpose ? 0 : 1];
        if (dr > -rows && dr < rows) {
          left = Math.max(left, -Math.addExact(dr, Math.multiplyExact(dc, rows)));
        }
      }
      mBoundary = BigInteger.ONE.shiftLeft(left).subtract(BigInteger.ONE);
      mStates = Map.of(mBoundary, Z.ONE);
      mAllowed = new BigInteger[rows];
      for (int r = 0; r < rows; ++r) {
        BigInteger choices = BigInteger.ZERO;
        for (final int[] move : moves) {
          final int dr = move[transpose ? 1 : 0];
          final int dc = move[transpose ? 0 : 1];
          if (dr >= -r && dr < rows - r) {
            choices = choices.setBit(Math.addExact(left, Math.addExact(dr, Math.multiplyExact(dc, rows))));
          }
        }
        mAllowed[r] = choices;
      }
    }

    private Map<BigInteger, Z> advance(final Map<BigInteger, Z> states, final BigInteger allowed) {
      final Map<BigInteger, Z> next = new HashMap<>();
      for (final Map.Entry<BigInteger, Z> e : states.entrySet()) {
        final BigInteger used = e.getKey();
        final BigInteger survivors = used.shiftRight(1);
        if (!used.testBit(0)) {
          // The leftmost target is about to leave the band and must be used now.
          if (allowed.testBit(0)) {
            next.merge(survivors, e.getValue(), Z::add);
          }
        } else {
          BigInteger free = allowed.andNot(used);
          while (free.signum() != 0) {
            final int bit = free.getLowestSetBit();
            next.merge(survivors.setBit(bit - 1), e.getValue(), Z::add);
            free = free.clearBit(bit);
          }
        }
      }
      return next;
    }

    private Z count(final int columns) {
      while (mColumns < columns && !mStates.isEmpty()) {
        for (final BigInteger allowed : mAllowed) {
          mStates = advance(mStates, allowed);
          if (mStates.isEmpty()) {
            return Z.ZERO;
          }
        }
        ++mColumns;
      }
      // Exactly the in-range targets must have been used at the right boundary.
      return mStates.getOrDefault(mBoundary, Z.ZERO);
    }
  }

  @Override
  public Z next() {
    return mTransfer.count(mLength++);
  }

  /**
   * Count bijections of the rectangle using the specified moves.
   * @param rows number of rows
   * @param columns number of columns
   * @param moves allowed (row, column) displacements
   * @return the number of bijections
   */
  public static Z count(final int rows, final int columns, final int[]... moves) {
    if (rows == 0 || columns == 0) {
      return Z.ONE;
    }
    return new Transfer(Math.min(rows, columns), rows > columns, moves).count(Math.max(rows, columns));
  }
}
