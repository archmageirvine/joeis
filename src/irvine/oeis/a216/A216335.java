package irvine.oeis.a216;

import irvine.oeis.GridColorPartitions;
import irvine.oeis.GridColorPartitions.Board;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A216335
 * @author Gregory Morse
 */
public class A216335 extends ArraySelector {

  /** Construct the sequence. */
  public A216335() {
    super(1, new GridColorPartitions(Board.EVEN, Directions.HORIZONTAL_ANTIDIAGONAL), 1, n -> new int[] {n, 5});
  }
}
