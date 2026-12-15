package irvine.oeis.a207;

import irvine.oeis.GridColorPartitions;
import irvine.oeis.GridColorPartitions.Board;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A207980
 * @author Gregory Morse
 */
public class A207980 extends ArraySelector {

  /** Construct the sequence. */
  public A207980() {
    super(1, new GridColorPartitions(Board.ALL, Directions.BOTH_DIAGONALS), 1, n -> new int[] {n, 4});
  }
}
