package irvine.oeis.a229;

import irvine.oeis.array.NeighborColorings;

/**
 * A229845 Number of nX6 0..2 arrays x(i,j) with each element horizontally or vertically next to at least one element with value 2-x(i,j).
 * @author Gregory Morse
 */
public class A229845 extends NeighborColorings {

  /** Construct the sequence. */
  public A229845() {
    super(6, 3, true, true, false, false);
  }
}
