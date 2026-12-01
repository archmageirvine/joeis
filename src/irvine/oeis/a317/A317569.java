package irvine.oeis.a317;

import irvine.oeis.KingNeighborArray;

/**
 * A317569 Number of nX5 0..1 arrays with every element unequal to 0, 1, 2, 3, 4, 6, 7 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A317569 extends KingNeighborArray {

  /** Construct the sequence. */
  public A317569() {
    super(5, false, 0, 1, 2, 3, 4, 6, 7, 8);
  }
}
