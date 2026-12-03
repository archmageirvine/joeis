package irvine.oeis.a123;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A123310 Row sums of triangle A123305.
 * @author Gregory Morse
 */
public class A123310 extends RowSumSequence {

  /** Construct the sequence. */
  public A123310() {
    super(new A123305());
  }
}
