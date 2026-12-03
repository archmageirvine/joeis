package irvine.oeis.a128;

import irvine.oeis.LambdaSequence;

/**
 * A128572 Row 2 of table A128570.
 * @author Gregory Morse
 */
public class A128572 extends LambdaSequence {

  /** Construct the sequence. */
  public A128572() {
    super(0, new A128570().row(2));
  }
}
