package irvine.oeis.array;

import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * Arrays in which every cell differs modulo k+1 from the sum of its neighbors.
 * @author Gregory Morse
 */
public class ModularNeighborAvoidance extends UpperLeftTriangle {

  /** Neighborhoods on the lower triangular set of cells. */
  public enum Board {
    /** Horizontal and vertical neighbors in the lower triangle. */
    LOWER,
    /** Reflect neighbors across the main diagonal. */
    SYMMETRIC,
    /** Six neighbors on the triangular lattice. */
    TRIANGULAR
  }

  private final Board mBoard;

  /**
   * Construct the array.
   * @param board neighborhood convention
   */
  public ModularNeighborAvoidance(final Board board) {
    super(1);
    hasRAM(true);
    mBoard = board;
  }

  private int index(final int i, final int j) {
    return i * (i + 1) / 2 + j;
  }

  private void neighbor(final int[][] a, final int cell, final int i, final int j, final int n) {
    if (i >= 0 && j >= 0 && i < n && j < n) {
      if (j <= i) {
        --a[index(i, j)][cell];
      } else if (mBoard == Board.SYMMETRIC) {
        --a[index(j, i)][cell];
      }
    }
  }

  private int[][] transpose(final int n) {
    final int size = index(n, 0);
    final int[][] a = new int[size][size];
    for (int i = 0; i < n; ++i) {
      for (int j = 0; j <= i; ++j) {
        final int cell = index(i, j);
        ++a[cell][cell];
        for (int d = -1; d <= 1; d += 2) {
          neighbor(a, cell, i + d, j, n);
          neighbor(a, cell, i, j + d, n);
          if (mBoard == Board.TRIANGULAR) {
            neighbor(a, cell, i + d, j + d, n);
          }
        }
      }
    }
    return a;
  }

  // Euclidean row operations work even when a pivot is not a unit.
  private int[] echelon(final int[][] a, final int q) {
    final int[] pivot = new int[a.length];
    int row = 0;
    for (int col = 0; col < a.length; ++col) {
      for (int r = row + 1; r < a.length; ++r) {
        while (a[r][col] != 0) {
          final int factor = a[row][col] / a[r][col];
          for (int j = col; j < a.length; ++j) {
            a[row][j] = (int) ((a[row][j] - (long) factor * a[r][j]) % q);
          }
          final int[] tmp = a[row];
          a[row] = a[r];
          a[r] = tmp;
        }
      }
      if (a[row][col] != 0) {
        pivot[col] = ++row;
      }
    }
    return pivot;
  }

  private Z sum(final int[][] a, final int[] pivot, final int[] x, final int q, final int col) {
    if (col < 0) {
      return Z.ONE;
    }
    final int row = pivot[col] - 1;
    long s = 0;
    if (row >= 0) {
      for (int j = col + 1; j < x.length; ++j) {
        s = (s + (long) a[row][j] * x[j]) % q;
      }
    }
    Z total = Z.ZERO;
    for (int v = 0; v < q; ++v) {
      if (row < 0 || (s + (long) a[row][col] * v) % q == 0) {
        x[col] = v;
        total = total.add(sum(a, pivot, x, q, col - 1).multiply(v == 0 ? q - 1 : -1));
      }
    }
    return total;
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    // Character orthogonality leaves only the kernel of the transpose
    // of I minus adjacency. Summing a character over nonzero residues
    // gives q-1 at frequency zero and -1 otherwise.
    final int[][] a = transpose(n);
    return sum(a, echelon(a, k + 1), new int[a.length], k + 1, a.length - 1);
  }
}
