package irvine.oeis.a215;

import irvine.oeis.GridColorPartitions;
import irvine.oeis.GridColorPartitions.Board;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A215959
 * @author Gregory Morse
 */
public class A215959 extends GridColorPartitions {

  /** Construct the sequence. */
  public A215959() {
    super(Board.EVEN, Directions.VERTICAL_DIAGONAL);
  }
}
