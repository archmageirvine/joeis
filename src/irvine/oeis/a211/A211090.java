package irvine.oeis.a211;

import irvine.oeis.array.SymmetricNeighborCounts;

/**
 * A211090 1/4 the number of n X n 0..3 symmetric matrices with every element equal to zero, one, two or four horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A211090 extends SymmetricNeighborCounts {

  /** Construct the sequence. */
  public A211090() {
    super(4, 0b10111, false);
  }
}
