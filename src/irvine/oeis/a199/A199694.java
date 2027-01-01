package irvine.oeis.a199;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A199694 Row sums of the triangle in A199333.
 * @author Gregory Morse
 */
public class A199694 extends RowSumSequence {

  /** Construct the sequence. */
  public A199694() {
    super(0, new A199333());
  }
}
