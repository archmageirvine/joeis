package irvine.oeis.a300;

import irvine.oeis.KingNeighborArray;

/**
 * A300037 Number of nX5 0..1 arrays with every element equal to 1, 2, 3, 4, 6, 7 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A300037 extends KingNeighborArray {

  /** Construct the sequence. */
  public A300037() {
    super(5, true, 1, 2, 3, 4, 6, 7, 8);
  }
}
