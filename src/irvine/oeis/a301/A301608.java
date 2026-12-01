package irvine.oeis.a301;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A301608 T(n,k)=Number of nXk 0..1 arrays with every element equal to 0, 2 or 3 horizontally or vertically adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A301608 extends KingNeighborTable {

  /** Construct the sequence. */
  public A301608() {
    super(Directions.VERTICAL, true, 0, 2, 3);
  }
}
