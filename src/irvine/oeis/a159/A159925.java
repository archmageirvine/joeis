package irvine.oeis.a159;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A159925 Row sums of triangle A159924.
 * @author Gregory Morse
 */
public class A159925 extends RowSumSequence {

  /** Construct the sequence. */
  public A159925() {
    super(1, new A159924());
  }
}
