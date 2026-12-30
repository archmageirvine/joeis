package irvine.oeis.a105;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A105595 Row sums of number triangle A105594.
 * @author Gregory Morse
 */
public class A105595 extends RowSumSequence {

  /** Construct the sequence. */
  public A105595() {
    super(0, new A105594());
  }
}
