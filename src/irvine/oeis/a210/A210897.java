package irvine.oeis.a210;

import irvine.oeis.array.SymmetricDegreeTwo;

/**
 * A210897 Number of (2n)X(2n) 0..2 symmetric matrices with every element equal to two horizontal and vertical neighbors, and new values 0..2 introduced in lower triangle row major order.
 * @author Gregory Morse
 */
public class A210897 extends SymmetricDegreeTwo {

  /** Construct the sequence. */
  public A210897() {
    super(3, true);
  }
}
