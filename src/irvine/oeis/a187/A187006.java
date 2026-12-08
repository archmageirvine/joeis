package irvine.oeis.a187;

import irvine.oeis.LambdaSequence;

/**
 * A187006 A diagonal of triangle A187005.
 * @author Gregory Morse
 */
public class A187006 extends LambdaSequence {

  /** Construct the sequence. */
  public A187006() {
    super(1, new A187005().offDiagonal(1, 1));
  }
}
