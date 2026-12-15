package irvine.oeis.a216;

import irvine.oeis.GridColorPartitions;
import irvine.oeis.GridColorPartitions.Board;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A216461
 * @author Gregory Morse
 */
public class A216461 extends ArraySelector {

  /** Construct the sequence. */
  public A216461() {
    super(1, new GridColorPartitions(Board.EVEN, Directions.DIAGONAL_ANTIDIAGONAL), 1, n -> new int[] {3, n});
  }
}
