package irvine.oeis.a216;

import irvine.oeis.GridColorPartitions;
import irvine.oeis.GridColorPartitions.Board;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A216338
 * @author Gregory Morse
 */
public class A216338 extends GridColorPartitions {

  /** Construct the sequence. */
  public A216338() {
    super(Board.EVEN, Directions.HORIZONTAL_ANTIDIAGONAL);
  }
}
