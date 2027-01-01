package irvine.oeis.a092;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A092822 Row sums of A092821.
 * @author Gregory Morse
 */
public class A092822 extends RowSumSequence {

  /** Construct the sequence. */
  public A092822() {
    super(0, new A092821());
  }
}
