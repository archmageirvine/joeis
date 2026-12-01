package irvine.oeis.a299;

import irvine.oeis.KingNeighborArray;

/**
 * A299578 Number of nX5 0..1 arrays with every element equal to 0, 3, 4, 5, 7 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A299578 extends KingNeighborArray {

  /** Construct the sequence. */
  public A299578() {
    super(5, true, 0, 3, 4, 5, 7, 8);
  }
}
