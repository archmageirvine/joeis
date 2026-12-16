package irvine.oeis.a216;

import irvine.oeis.GridColorPartitions;
import irvine.oeis.GridColorPartitions.Board;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A216608 Number of horizontal, diagonal and antidiagonal neighbor colorings of the odd squares of an n X n array with new integer colors introduced in row major order.
 * @author Gregory Morse
 */
public class A216608 extends ArraySelector {

  /** Construct the sequence. */
  public A216608() {
    super(1, new GridColorPartitions(Board.ODD, Directions.DIAGONAL_ANTIDIAGONAL), 1, n -> new int[] {n, n});
  }
}
