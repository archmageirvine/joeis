package irvine.oeis.a301;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A301669 T(n,k)=Number of nXk 0..1 arrays with every element equal to 1, 2 or 4 horizontally or vertically adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A301669 extends KingNeighborTable {

  /** Construct the sequence. */
  public A301669() {
    super(Directions.VERTICAL, true, 1, 2, 4);
  }
}
