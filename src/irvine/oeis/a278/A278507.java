package irvine.oeis.a278;

import irvine.math.z.Z;
import irvine.oeis.triangle.SquareAntidiagonalArray;

/**
 * A278507 Square array A(row,col) where row n lists the numbers removed in round n of Flavius sieve. Array is read by antidiagonals A(1,1), A(1,2), A(2,1), A(1,3), A(2,2), A(3,1), ...
 * @author Gregory Morse
 */
public class A278507 extends SquareAntidiagonalArray {

  /** Construct the sequence. */
  public A278507() {
    super(1, A278507::removed);
  }

  static Z removed(final int row, final int col) {
    return A278482.index(row - 1, (row + 1L) * col - 1).add(1);
  }
}
