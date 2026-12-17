package irvine.oeis.a211;

import irvine.oeis.array.SymmetricNeighborCounts;

/**
 * A211052 1/3 the number of n X n 0..2 symmetric matrices with every element equal to one, two, three or four horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A211052 extends SymmetricNeighborCounts {

  /** Construct the sequence. */
  public A211052() {
    super(3, 0b11110, false);
  }
}
