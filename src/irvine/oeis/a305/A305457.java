package irvine.oeis.a305;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A305457 T(n,k)=Number of nXk 0..1 arrays with every element unequal to 2, 3, 4, 5 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A305457 extends KingNeighborTable {

  /** Construct the sequence. */
  public A305457() {
    super(Directions.KING, false, 2, 3, 4, 5, 8);
  }
}
