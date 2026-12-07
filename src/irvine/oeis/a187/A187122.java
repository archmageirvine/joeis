package irvine.oeis.a187;

import irvine.oeis.LambdaSequence;

/**
 * A187122 A diagonal of triangle A187120.
 * @author Gregory Morse
 */
public class A187122 extends LambdaSequence {

  /** Construct the sequence. */
  public A187122() {
    super(3, new A187120().offDiagonal(2, 3));
  }
}
