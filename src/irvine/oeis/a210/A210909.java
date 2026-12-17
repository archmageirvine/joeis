package irvine.oeis.a210;

import irvine.oeis.array.SymmetricNeighborCounts;

/**
 * A210909 Number of n X n 0..2 symmetric matrices with every element equal to zero, one, three or four horizontal and vertical neighbors, and new values 0..2 introduced in lower triangle row major order.
 * @author Gregory Morse
 */
public class A210909 extends SymmetricNeighborCounts {

  /** Construct the sequence. */
  public A210909() {
    super(3, 0b11011, true);
  }
}
