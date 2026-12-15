package irvine.oeis.a216;

import irvine.oeis.GridColorPartitions;
import irvine.oeis.GridColorPartitions.Board;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A216460
 * @author Gregory Morse
 */
public class A216460 extends GridColorPartitions {

  /** Construct the sequence. */
  public A216460() {
    super(Board.EVEN, Directions.DIAGONAL_ANTIDIAGONAL);
  }
}
