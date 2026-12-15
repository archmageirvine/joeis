package irvine.oeis.a216;

import irvine.oeis.GridColorPartitions;
import irvine.oeis.GridColorPartitions.Board;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A216343
 * @author Gregory Morse
 */
public class A216343 extends ArraySelector {

  /** Construct the sequence. */
  public A216343() {
    super(1, new GridColorPartitions(Board.EVEN, Directions.HORIZONTAL_ANTIDIAGONAL), 1, n -> new int[] {7, n});
  }
}
