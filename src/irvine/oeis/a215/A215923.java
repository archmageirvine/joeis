package irvine.oeis.a215;

import irvine.oeis.GridColorPartitions;
import irvine.oeis.GridColorPartitions.Board;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A215923 Number of diagonal and antidiagonal neighbor colorings of the odd squares of an nX7 array with new integer colors introduced in row major order.
 * @author Gregory Morse
 */
public class A215923 extends ArraySelector {

  /** Construct the sequence. */
  public A215923() {
    super(1, new GridColorPartitions(Board.ODD, Directions.BOTH_DIAGONALS), 1, n -> new int[] {n, 7});
  }
}
