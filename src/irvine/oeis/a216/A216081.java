package irvine.oeis.a216;

import irvine.oeis.GridColorPartitions;
import irvine.oeis.GridColorPartitions.Board;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A216081 Number of horizontal and antidiagonal neighbor colorings of the odd squares of an n X 5 array with new integer colors introduced in row major order.
 * @author Gregory Morse
 */
public class A216081 extends ArraySelector {

  /** Construct the sequence. */
  public A216081() {
    super(1, new GridColorPartitions(Board.ODD, Directions.HORIZONTAL_ANTIDIAGONAL), 1, n -> new int[] {n, 5});
  }
}
