package irvine.oeis.a215;

import irvine.oeis.GridColorPartitions;
import irvine.oeis.GridColorPartitions.Board;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A215921 Number of diagonal and antidiagonal neighbor colorings of the odd squares of an n X 3 array with new integer colors introduced in row major order.
 * @author Gregory Morse
 */
public class A215921 extends ArraySelector {

  /** Construct the sequence. */
  public A215921() {
    super(1, new GridColorPartitions(Board.ODD, Directions.BOTH_DIAGONALS), 1, n -> new int[] {n, 3});
  }
}
