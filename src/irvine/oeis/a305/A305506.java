package irvine.oeis.a305;

import irvine.oeis.KingNeighborArray;

/**
 * A305506 Number of nX5 0..1 arrays with every element unequal to 2, 3, 4, 6 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A305506 extends KingNeighborArray {

  /** Construct the sequence. */
  public A305506() {
    super(5, false, 2, 3, 4, 6, 8);
  }
}
