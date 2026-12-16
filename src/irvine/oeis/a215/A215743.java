package irvine.oeis.a215;

import irvine.oeis.GridColorPartitions;
import irvine.oeis.GridColorPartitions.Board;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A215743 Number of horizontal, vertical, diagonal and antidiagonal neighbor colorings of the odd squares of an n X 6 array with new integer colors introduced in row major order.
 * @author Gregory Morse
 */
public class A215743 extends ArraySelector {

  /** Construct the sequence. */
  public A215743() {
    super(0, new GridColorPartitions(Board.ODD, Directions.KING), 0, n -> new int[] {n, 6});
  }
}
