package irvine.oeis.a208;

import irvine.oeis.GridColorPartitions;
import irvine.oeis.GridColorPartitions.Board;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A208019
 * @author Gregory Morse
 */
public class A208019 extends ArraySelector {

  /** Construct the sequence. */
  public A208019() {
    super(1, new GridColorPartitions(Board.ALL, Directions.KING), 1, n -> new int[] {n, 4});
  }
}
