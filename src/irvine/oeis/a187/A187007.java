package irvine.oeis.a187;

import irvine.oeis.LambdaSequence;

/**
 * A187007 A diagonal of triangle A187005.
 * @author Gregory Morse
 */
public class A187007 extends LambdaSequence {

  /** Construct the sequence. */
  public A187007() {
    super(1, new A187005().offDiagonal(2, 1));
  }
}
