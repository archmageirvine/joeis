package irvine.oeis.a216;

import irvine.oeis.GridColorPartitions;
import irvine.oeis.GridColorPartitions.Board;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A216341 Number of horizontal and antidiagonal neighbor colorings of the even squares of a 5Xn array with new integer colors introduced in row major order.
 * @author Gregory Morse
 */
public class A216341 extends ArraySelector {

  /** Construct the sequence. */
  public A216341() {
    super(1, new GridColorPartitions(Board.EVEN, Directions.HORIZONTAL_ANTIDIAGONAL), 1, n -> new int[] {5, n});
  }
}
