package irvine.oeis.a300;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A300342 T(n,k)=Number of nXk 0..1 arrays with every element equal to 0, 2, 3, 4, 5, 6, 7 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A300342 extends KingNeighborTable {

  /** Construct the sequence. */
  public A300342() {
    super(Directions.KING, true, 0, 2, 3, 4, 5, 6, 7, 8);
  }
}
