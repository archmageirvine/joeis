package irvine.oeis.a216;

import irvine.oeis.GridColorPartitions;
import irvine.oeis.GridColorPartitions.Board;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A216031 T(n,k) is the number of horizontal, vertical and diagonal neighbor colorings of the odd squares of an n X k array with new integer colors introduced in row major order.
 * @author Gregory Morse
 */
public class A216031 extends GridColorPartitions {

  /** Construct the sequence. */
  public A216031() {
    super(Board.ODD, Directions.VERTICAL_DIAGONAL);
  }
}
