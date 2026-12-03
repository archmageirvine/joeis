package irvine.oeis.a128;

import irvine.oeis.LambdaSequence;

/**
 * A128576 Row 6 of table A128570.
 * @author Gregory Morse
 */
public class A128576 extends LambdaSequence {

  /** Construct the sequence. */
  public A128576() {
    super(0, new A128570().row(6));
  }
}
