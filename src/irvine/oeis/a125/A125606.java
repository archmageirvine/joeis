package irvine.oeis.a125;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A125606 Row sums of A125605.
 * @author Gregory Morse
 */
public class A125606 extends RowSumSequence {

  /** Construct the sequence. */
  public A125606() {
    super(0, new A125605());
  }
}
