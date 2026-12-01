package irvine.oeis.a300;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A300035 T(n,k)=Number of nXk 0..1 arrays with every element equal to 0, 2, 3, 4, 6, 7 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A300035 extends KingNeighborTable {

  /** Construct the sequence. */
  public A300035() {
    super(Directions.KING, true, 0, 2, 3, 4, 6, 7, 8);
  }
}
