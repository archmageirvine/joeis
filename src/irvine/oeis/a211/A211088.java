package irvine.oeis.a211;

import irvine.oeis.array.SymmetricNeighborCounts;

/**
 * A211088 1/4 the number of n X n 0..3 symmetric matrices with every element equal to zero, two or four horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A211088 extends SymmetricNeighborCounts {

  /** Construct the sequence. */
  public A211088() {
    super(4, 0b10101, false);
  }
}
