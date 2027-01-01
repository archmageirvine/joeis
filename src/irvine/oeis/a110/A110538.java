package irvine.oeis.a110;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A110538 Row sums of A110537 viewed as a number triangle.
 * @author Gregory Morse
 */
public class A110538 extends RowSumSequence {

  /** Construct the sequence. */
  public A110538() {
    super(1, new A110537());
  }
}
