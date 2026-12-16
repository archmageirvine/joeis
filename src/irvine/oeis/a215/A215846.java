package irvine.oeis.a215;

import irvine.oeis.GridColorPartitions;
import irvine.oeis.GridColorPartitions.Board;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A215846 Number of horizontal, vertical, diagonal and antidiagonal neighbor colorings of the even squares of an n X 7 array with new integer colors introduced in row major order.
 * @author Gregory Morse
 */
public class A215846 extends ArraySelector {

  /** Construct the sequence. */
  public A215846() {
    super(0, new GridColorPartitions(Board.EVEN, Directions.KING), 0, n -> new int[] {n, 7});
  }
}
