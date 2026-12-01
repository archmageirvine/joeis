package irvine.oeis.a305;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A305223 T(n,k)=Number of nXk 0..1 arrays with every element unequal to 2, 3, 5, 6 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A305223 extends KingNeighborTable {

  /** Construct the sequence. */
  public A305223() {
    super(Directions.KING, false, 2, 3, 5, 6, 7);
  }
}
