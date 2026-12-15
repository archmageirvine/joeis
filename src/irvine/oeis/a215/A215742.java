package irvine.oeis.a215;

import irvine.oeis.GridColorPartitions;
import irvine.oeis.GridColorPartitions.Board;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A215742
 * @author Gregory Morse
 */
public class A215742 extends ArraySelector {

  /** Construct the sequence. */
  public A215742() {
    super(0, new GridColorPartitions(Board.ODD, Directions.KING), 0, n -> new int[] {n, 5});
  }
}
