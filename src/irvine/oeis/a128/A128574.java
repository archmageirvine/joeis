package irvine.oeis.a128;

import irvine.oeis.LambdaSequence;

/**
 * A128574 Row 4 of table A128570.
 * @author Gregory Morse
 */
public class A128574 extends LambdaSequence {

  /** Construct the sequence. */
  public A128574() {
    super(0, new A128570().row(4));
  }
}
