package irvine.oeis.a216;

import irvine.oeis.GridColorPartitions;
import irvine.oeis.GridColorPartitions.Board;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A216338 T(n,k) = Number of horizontal and antidiagonal neighbor colorings of the even squares of an n X k array with new integer colors introduced in row major order.
 * @author Gregory Morse
 */
public class A216338 extends GridColorPartitions {

  /** Construct the sequence. */
  public A216338() {
    super(Board.EVEN, Directions.HORIZONTAL_ANTIDIAGONAL);
  }
}
