package irvine.oeis.a215;

import irvine.oeis.GridColorPartitions;
import irvine.oeis.GridColorPartitions.Board;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A215847
 * @author Gregory Morse
 */
public class A215847 extends GridColorPartitions {

  /** Construct the sequence. */
  public A215847() {
    super(Board.EVEN, Directions.KING);
  }
}
