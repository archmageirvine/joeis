package irvine.oeis.a128;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A128595 Row sums of triangle A128592.
 * @author Gregory Morse
 */
public class A128595 extends RowSumSequence {

  /** Construct the sequence. */
  public A128595() {
    super(0, new A128592());
  }
}
