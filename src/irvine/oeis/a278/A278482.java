package irvine.oeis.a278;

import irvine.math.z.Z;
import irvine.oeis.triangle.SquareAntidiagonalArray;

/**
 * A278482 Square array A(n,k): A(0, n) = n; A(k, n) = A(k-1, floor(n*(k+1)/k)), for k &gt;= 1, read by descending antidiagonals as A(0,0), A(0,1), A(1,0), A(0,2), A(1,1), A(2,0), ...
 * @author Gregory Morse
 */
public class A278482 extends SquareAntidiagonalArray {

  /** Construct the sequence. */
  public A278482() {
    super(0, (n, k) -> index(n, k));
  }

  // Undo the sieve steps, working with zero-based positions.
  static Z index(final int row, final long col) {
    Z pos = Z.valueOf(col);
    for (int j = row; j > 0; --j) {
      pos = pos.add(pos.divide(j));
    }
    return pos;
  }
}
