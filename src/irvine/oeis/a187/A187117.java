package irvine.oeis.a187;

import irvine.oeis.LambdaSequence;

/**
 * A187117 A diagonal of triangle A187115.
 * @author Gregory Morse
 */
public class A187117 extends LambdaSequence {

  /** Construct the sequence. */
  public A187117() {
    super(2, new A187115().offDiagonal(2, 2));
  }
}
