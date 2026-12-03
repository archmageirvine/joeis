package irvine.oeis.a128;

import irvine.oeis.LambdaSequence;

/**
 * A128573 Row 3 of table A128570.
 * @author Gregory Morse
 */
public class A128573 extends LambdaSequence {

  /** Construct the sequence. */
  public A128573() {
    super(0, new A128570().row(3));
  }
}
