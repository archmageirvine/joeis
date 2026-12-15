package irvine.oeis.a216;

import irvine.oeis.GridColorPartitions;
import irvine.oeis.GridColorPartitions.Board;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A216026
 * @author Gregory Morse
 */
public class A216026 extends ArraySelector {

  /** Construct the sequence. */
  public A216026() {
    super(1, new GridColorPartitions(Board.ODD, Directions.VERTICAL_DIAGONAL), 1, n -> new int[] {n, 3});
  }
}
