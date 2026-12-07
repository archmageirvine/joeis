package irvine.oeis.a299;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A299668 T(n,k)=Number of nXk 0..1 arrays with every element equal to 0, 1, 2, 3, 4, 6 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A299668 extends KingNeighborTable {

  /** Construct the sequence. */
  public A299668() {
    super(Directions.KING, true, 0, 1, 2, 3, 4, 6, 7);
  }
}
