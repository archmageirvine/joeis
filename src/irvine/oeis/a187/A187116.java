package irvine.oeis.a187;

import irvine.oeis.LambdaSequence;

/**
 * A187116 A diagonal of triangle A187115.
 * @author Gregory Morse
 */
public class A187116 extends LambdaSequence {

  /** Construct the sequence. */
  public A187116() {
    super(2, new A187115().offDiagonal(1, 2));
  }
}
