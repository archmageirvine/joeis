package irvine.oeis.a114;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A114105 The sum of the next n terms of A114103.
 * @author Gregory Morse
 */
public class A114105 extends RowSumSequence {

  /** Construct the sequence. */
  public A114105() {
    super(1, new A114103());
  }
}
