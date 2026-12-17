package irvine.oeis.a211;

import irvine.oeis.array.SymmetricNeighborCounts;

/**
 * A211046 1/3 the number of n X n 0..2 symmetric matrices with every element equal to zero, two or four horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A211046 extends SymmetricNeighborCounts {

  /** Construct the sequence. */
  public A211046() {
    super(3, 0b10101, false);
  }
}
