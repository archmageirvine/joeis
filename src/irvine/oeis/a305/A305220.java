package irvine.oeis.a305;

import irvine.oeis.KingNeighborArray;

/**
 * A305220 Number of nX5 0..1 arrays with every element unequal to 2, 3, 5, 6 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A305220 extends KingNeighborArray {

  /** Construct the sequence. */
  public A305220() {
    super(5, false, 2, 3, 5, 6, 7);
  }
}
