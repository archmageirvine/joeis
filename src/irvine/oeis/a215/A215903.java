package irvine.oeis.a215;

import irvine.oeis.GridColorPartitions;
import irvine.oeis.GridColorPartitions.Board;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A215903 Number of diagonal and antidiagonal neighbor colorings of the even squares of an n X 7 array with new integer colors introduced in row major order.
 * @author Gregory Morse
 */
public class A215903 extends ArraySelector {

  /** Construct the sequence. */
  public A215903() {
    super(1, new GridColorPartitions(Board.EVEN, Directions.BOTH_DIAGONALS), 1, n -> new int[] {n, 7});
  }
}
