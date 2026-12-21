package irvine.oeis.a105;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A105628 Row sums of triangle A105626.
 * @author Gregory Morse
 */
public class A105628 extends RowSumSequence {

  /** Construct the sequence. */
  public A105628() {
    super(0, new A105626());
  }
}
