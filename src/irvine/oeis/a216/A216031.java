package irvine.oeis.a216;

import irvine.oeis.GridColorPartitions;
import irvine.oeis.GridColorPartitions.Board;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A216031
 * @author Gregory Morse
 */
public class A216031 extends GridColorPartitions {

  /** Construct the sequence. */
  public A216031() {
    super(Board.ODD, Directions.VERTICAL_DIAGONAL);
  }
}
