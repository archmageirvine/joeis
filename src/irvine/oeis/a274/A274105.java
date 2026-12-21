package irvine.oeis.a274;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A274105 Triangle read by rows: T(n,k) = number of configurations of k nonattacking bishops on the black squares of an n X n chessboard (0 &lt;= k &lt;= n - [n&gt;1]).
 * @author Gregory Morse
 */
public class A274105 extends LambdaTable {

  /**
   * Count bishops on one color of the board.
   * @param black true for black squares
   */
  protected A274105(final boolean black) {
    super(0, 0, n -> new Integer[] {0, n == 0 || (black && n == 1) ? n : n - 1}, (n, k) -> {
      final int diagonals = (n + (black ? 1 : 0)) / 2;
      Z sum = Z.ZERO;
      for (int j = 0; j <= Math.min(k, diagonals); ++j) {
        sum = sum.add(Binomial.binomial(diagonals, j).multiply(Functions.STIRLING2.z(n - j, n - k)));
      }
      return sum;
    });
  }

  /** Construct the sequence. */
  public A274105() {
    this(true);
  }
}
