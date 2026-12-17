package irvine.oeis.a210;

import irvine.oeis.array.SymmetricNeighborCounts;

/**
 * A210933 Number of n X n 0..3 symmetric matrices with every element equal to zero, two, three or four horizontal and vertical neighbors, and new values 0..3 introduced in lower triangle row major order.
 * @author Gregory Morse
 */
public class A210933 extends SymmetricNeighborCounts {

  /** Construct the sequence. */
  public A210933() {
    super(4, 0b11101, true);
  }
}
