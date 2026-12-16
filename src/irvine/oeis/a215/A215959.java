package irvine.oeis.a215;

import irvine.oeis.GridColorPartitions;
import irvine.oeis.GridColorPartitions.Board;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A215959 T(n,k)=Number of horizontal, vertical and diagonal neighbor colorings of the even squares of an nXk array with new integer colors introduced in row major order.
 * @author Gregory Morse
 */
public class A215959 extends GridColorPartitions {

  /** Construct the sequence. */
  public A215959() {
    super(Board.EVEN, Directions.VERTICAL_DIAGONAL);
  }
}
