package irvine.oeis.a216;

import irvine.oeis.GridColorPartitions;
import irvine.oeis.GridColorPartitions.Board;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A216612 T(n,k)=Number of horizontal, diagonal and antidiagonal neighbor colorings of the odd squares of an nXk array with new integer colors introduced in row major order.
 * @author Gregory Morse
 */
public class A216612 extends GridColorPartitions {

  /** Construct the sequence. */
  public A216612() {
    super(Board.ODD, Directions.DIAGONAL_ANTIDIAGONAL);
  }
}
