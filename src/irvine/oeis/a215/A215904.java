package irvine.oeis.a215;

import irvine.oeis.GridColorPartitions;
import irvine.oeis.GridColorPartitions.Board;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A215904
 * @author Gregory Morse
 */
public class A215904 extends GridColorPartitions {

  /** Construct the sequence. */
  public A215904() {
    super(Board.EVEN, Directions.BOTH_DIAGONALS);
  }
}
