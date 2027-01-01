package irvine.oeis.a128;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A128324 Row sums of triangle A128320.
 * @author Gregory Morse
 */
public class A128324 extends RowSumSequence {

  /** Construct the sequence. */
  public A128324() {
    super(0, new A128320());
  }
}
