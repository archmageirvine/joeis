package irvine.oeis.a128;

import irvine.oeis.LambdaSequence;

/**
 * A128571 Row 1 of table A128570.
 * @author Gregory Morse
 */
public class A128571 extends LambdaSequence {

  /** Construct the sequence. */
  public A128571() {
    super(0, new A128570().row(1));
  }
}
