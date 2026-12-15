package irvine.oeis.a216;

import irvine.oeis.GridColorPartitions;
import irvine.oeis.GridColorPartitions.Board;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A216331
 * @author Gregory Morse
 */
public class A216331 extends ArraySelector {

  /** Construct the sequence. */
  public A216331() {
    super(1, new GridColorPartitions(Board.EVEN, Directions.HORIZONTAL_ANTIDIAGONAL), 1, n -> new int[] {n, n});
  }
}
