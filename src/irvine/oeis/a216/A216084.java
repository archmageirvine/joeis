package irvine.oeis.a216;

import irvine.oeis.GridColorPartitions;
import irvine.oeis.GridColorPartitions.Board;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A216084
 * @author Gregory Morse
 */
public class A216084 extends GridColorPartitions {

  /** Construct the sequence. */
  public A216084() {
    super(Board.ODD, Directions.HORIZONTAL_ANTIDIAGONAL);
  }
}
