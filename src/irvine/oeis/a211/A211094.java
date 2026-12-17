package irvine.oeis.a211;

import irvine.oeis.array.SymmetricNeighborCounts;

/**
 * A211094 1/4 the number of n X n 0..3 symmetric matrices with every element equal to one, two, three or four horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A211094 extends SymmetricNeighborCounts {

  /** Construct the sequence. */
  public A211094() {
    super(4, 0b11110, false);
  }
}
