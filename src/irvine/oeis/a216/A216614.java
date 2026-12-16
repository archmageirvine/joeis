package irvine.oeis.a216;

import irvine.oeis.GridColorPartitions;
import irvine.oeis.GridColorPartitions.Board;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A216614 Number of horizontal, diagonal and antidiagonal neighbor colorings of the odd squares of a 5Xn array with new integer colors introduced in row major order.
 * @author Gregory Morse
 */
public class A216614 extends ArraySelector {

  /** Construct the sequence. */
  public A216614() {
    super(1, new GridColorPartitions(Board.ODD, Directions.DIAGONAL_ANTIDIAGONAL), 1, n -> new int[] {5, n});
  }
}
