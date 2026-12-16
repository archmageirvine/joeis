package irvine.oeis.a216;

import irvine.oeis.GridColorPartitions;
import irvine.oeis.GridColorPartitions.Board;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A216085 Number of horizontal and antidiagonal neighbor colorings of the odd squares of a 3Xn array with new integer colors introduced in row major order.
 * @author Gregory Morse
 */
public class A216085 extends ArraySelector {

  /** Construct the sequence. */
  public A216085() {
    super(1, new GridColorPartitions(Board.ODD, Directions.HORIZONTAL_ANTIDIAGONAL), 1, n -> new int[] {3, n});
  }
}
