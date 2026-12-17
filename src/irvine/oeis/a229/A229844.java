package irvine.oeis.a229;

import irvine.oeis.array.NeighborColorings;

/**
 * A229844 Number of nX5 0..2 arrays x(i,j) with each element horizontally or vertically next to at least one element with value 2-x(i,j).
 * @author Gregory Morse
 */
public class A229844 extends NeighborColorings {

  /** Construct the sequence. */
  public A229844() {
    super(5, 3, true, true, false, false);
  }
}
