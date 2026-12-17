package irvine.oeis.a211;

import irvine.oeis.array.SymmetricNeighborCounts;

/**
 * A211037 1/3 the number of n X n 0..2 symmetric matrices with every element equal to zero or two horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A211037 extends SymmetricNeighborCounts {

  /** Construct the sequence. */
  public A211037() {
    super(3, 0b00101, false);
  }
}
