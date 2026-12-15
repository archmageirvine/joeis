package irvine.oeis.a208;

import irvine.oeis.GridColorPartitions;
import irvine.oeis.GridColorPartitions.Board;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A208303
 * @author Gregory Morse
 */
public class A208303 extends ArraySelector {

  /** Construct the sequence. */
  public A208303() {
    super(0, new GridColorPartitions(Board.ALL, Directions.HORIZONTAL_ANTIDIAGONAL), 0, n -> new int[] {3, n});
  }
}
