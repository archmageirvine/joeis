package irvine.oeis.a215;

import irvine.oeis.GridColorPartitions;
import irvine.oeis.GridColorPartitions.Board;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A215924
 * @author Gregory Morse
 */
public class A215924 extends GridColorPartitions {

  /** Construct the sequence. */
  public A215924() {
    super(Board.ODD, Directions.BOTH_DIAGONALS);
  }
}
