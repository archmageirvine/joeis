package irvine.oeis.a128;

import irvine.oeis.LambdaSequence;

/**
 * A128575 Row 5 of table A128570.
 * @author Gregory Morse
 */
public class A128575 extends LambdaSequence {

  /** Construct the sequence. */
  public A128575() {
    super(0, new A128570().row(5));
  }
}
