package irvine.oeis.a215;

import irvine.oeis.GridColorPartitions;
import irvine.oeis.GridColorPartitions.Board;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A215956 Number of horizontal, vertical and diagonal neighbor colorings of the even squares of an nX5 array with new integer colors introduced in row major order.
 * @author Gregory Morse
 */
public class A215956 extends ArraySelector {

  /** Construct the sequence. */
  public A215956() {
    super(1, new GridColorPartitions(Board.EVEN, Directions.VERTICAL_DIAGONAL), 1, n -> new int[] {n, 5});
  }
}
