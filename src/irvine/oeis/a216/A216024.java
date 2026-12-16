package irvine.oeis.a216;

import irvine.oeis.GridColorPartitions;
import irvine.oeis.GridColorPartitions.Board;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A216024 Number of horizontal, vertical and diagonal neighbor colorings of the odd squares of an n X n array with new integer colors introduced in row major order.
 * @author Gregory Morse
 */
public class A216024 extends ArraySelector {

  /** Construct the sequence. */
  public A216024() {
    super(1, new GridColorPartitions(Board.ODD, Directions.VERTICAL_DIAGONAL), 1, n -> new int[] {n, n});
  }
}
