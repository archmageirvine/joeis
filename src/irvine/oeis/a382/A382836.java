package irvine.oeis.a382;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A382836 Antidiagonal sums of A382835.
 * @author Gregory Morse
 */
public class A382836 extends RowSumSequence {

  /** Construct the sequence. */
  public A382836() {
    super(0, new A382835());
  }
}
