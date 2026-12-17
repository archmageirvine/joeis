package irvine.oeis.a211;

import irvine.oeis.array.SymmetricNeighborCounts;

/**
 * A211048 1/3 the number of n X n 0..2 symmetric matrices with every element equal to zero, one, two or four horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A211048 extends SymmetricNeighborCounts {

  /** Construct the sequence. */
  public A211048() {
    super(3, 0b10111, false);
  }
}
