package irvine.oeis.a158;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A158840 Row sums of triangle A158835.
 * @author Gregory Morse
 */
public class A158840 extends RowSumSequence {

  /** Construct the sequence. */
  public A158840() {
    super(0, new A158835());
  }
}
