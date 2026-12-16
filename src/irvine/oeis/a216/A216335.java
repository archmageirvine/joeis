package irvine.oeis.a216;

import irvine.oeis.GridColorPartitions;
import irvine.oeis.GridColorPartitions.Board;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A216335 Number of horizontal and antidiagonal neighbor colorings of the even squares of an n X 5 array with new integer colors introduced in row major order.
 * @author Gregory Morse
 */
public class A216335 extends ArraySelector {

  /** Construct the sequence. */
  public A216335() {
    super(1, new GridColorPartitions(Board.EVEN, Directions.HORIZONTAL_ANTIDIAGONAL), 1, n -> new int[] {n, 5});
  }
}
