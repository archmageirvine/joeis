package irvine.oeis.a210;

import irvine.oeis.array.SymmetricNeighborCounts;

/**
 * A210899 Number of n X n 0..2 symmetric matrices with every element equal to one or two horizontal and vertical neighbors, and new values 0..2 introduced in lower triangle row major order.
 * @author Gregory Morse
 */
public class A210899 extends SymmetricNeighborCounts {

  /** Construct the sequence. */
  public A210899() {
    super(3, 0b00110, true);
  }
}
