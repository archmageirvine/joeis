package irvine.oeis.a216;

import irvine.oeis.GridColorPartitions;
import irvine.oeis.GridColorPartitions.Board;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A216460 T(n,k)=Number of horizontal, diagonal and antidiagonal neighbor colorings of the even squares of an nXk array with new integer colors introduced in row major order.
 * @author Gregory Morse
 */
public class A216460 extends GridColorPartitions {

  /** Construct the sequence. */
  public A216460() {
    super(Board.EVEN, Directions.DIAGONAL_ANTIDIAGONAL);
  }
}
