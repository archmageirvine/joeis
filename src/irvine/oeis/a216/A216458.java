package irvine.oeis.a216;

import irvine.oeis.GridColorPartitions;
import irvine.oeis.GridColorPartitions.Board;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A216458 Number of horizontal, diagonal and antidiagonal neighbor colorings of the even squares of an nX5 array with new integer colors introduced in row major order.
 * @author Gregory Morse
 */
public class A216458 extends ArraySelector {

  /** Construct the sequence. */
  public A216458() {
    super(1, new GridColorPartitions(Board.EVEN, Directions.DIAGONAL_ANTIDIAGONAL), 1, n -> new int[] {n, 5});
  }
}
