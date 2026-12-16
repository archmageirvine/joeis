package irvine.oeis.a215;

import irvine.oeis.GridColorPartitions;
import irvine.oeis.GridColorPartitions.Board;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A215745 T(n,k)=Number of horizontal, vertical, diagonal and antidiagonal neighbor colorings of the odd squares of an nXk array with new integer colors introduced in row major order.
 * @author Gregory Morse
 */
public class A215745 extends GridColorPartitions {

  /** Construct the sequence. */
  public A215745() {
    super(Board.ODD, Directions.KING);
  }
}
