package irvine.oeis.a291;

import irvine.oeis.LambdaSequence;

/**
 * A291679 Main diagonal of A291678.
 * @author Gregory Morse
 */
public class A291679 extends LambdaSequence {

  /** Construct the sequence. */
  public A291679() {
    super(0, n -> new A291678().matrixElement(n, n));
  }
}
