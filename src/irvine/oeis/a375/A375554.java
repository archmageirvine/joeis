package irvine.oeis.a375;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A375554 Row sums of A375555.
 * @author Gregory Morse
 */
public class A375554 extends RowSumSequence {

  /** Construct the sequence. */
  public A375554() {
    super(0, new A375555());
  }
}
