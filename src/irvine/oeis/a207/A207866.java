package irvine.oeis.a207;

import irvine.oeis.GridColorPartitions;
import irvine.oeis.GridColorPartitions.Board;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A207866
 * @author Gregory Morse
 */
public class A207866 extends ArraySelector {

  /** Construct the sequence. */
  public A207866() {
    super(1, new GridColorPartitions(Board.ALL, Directions.VERTICAL), 1, n -> new int[] {n, 4});
  }
}
