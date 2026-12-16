package irvine.oeis.a215;

import irvine.oeis.GridColorPartitions;
import irvine.oeis.GridColorPartitions.Board;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A215847 T(n,k) is the number of horizontal, vertical, diagonal and antidiagonal neighbor colorings of the even squares of an n X k array with new integer colors introduced in row major order.
 * @author Gregory Morse
 */
public class A215847 extends GridColorPartitions {

  /** Construct the sequence. */
  public A215847() {
    super(Board.EVEN, Directions.KING);
  }
}
