package irvine.oeis.a216;

import irvine.oeis.GridColorPartitions;
import irvine.oeis.GridColorPartitions.Board;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A216028
 * @author Gregory Morse
 */
public class A216028 extends ArraySelector {

  /** Construct the sequence. */
  public A216028() {
    super(1, new GridColorPartitions(Board.ODD, Directions.VERTICAL_DIAGONAL), 1, n -> new int[] {n, 5});
  }
}
