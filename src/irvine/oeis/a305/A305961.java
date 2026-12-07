package irvine.oeis.a305;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A305961 T(n,k)=Number of nXk 0..1 arrays with every element unequal to 1, 2, 3, 4, 5 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A305961 extends KingNeighborTable {

  /** Construct the sequence. */
  public A305961() {
    super(Directions.KING, false, 1, 2, 3, 4, 5, 7);
  }
}
