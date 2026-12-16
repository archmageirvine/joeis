package irvine.oeis.a216;

import irvine.oeis.GridColorPartitions;
import irvine.oeis.GridColorPartitions.Board;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A216337 Number of horizontal and antidiagonal neighbor colorings of the even squares of an nX7 array with new integer colors introduced in row major order.
 * @author Gregory Morse
 */
public class A216337 extends ArraySelector {

  /** Construct the sequence. */
  public A216337() {
    super(1, new GridColorPartitions(Board.EVEN, Directions.HORIZONTAL_ANTIDIAGONAL), 1, n -> new int[] {n, 7});
  }
}
