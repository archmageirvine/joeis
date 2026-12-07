package irvine.oeis.a187;

import irvine.oeis.LambdaSequence;

/**
 * A187121 A diagonal of triangle A187120.
 * @author Gregory Morse
 */
public class A187121 extends LambdaSequence {

  /** Construct the sequence. */
  public A187121() {
    super(3, new A187120().offDiagonal(1, 3));
  }
}
