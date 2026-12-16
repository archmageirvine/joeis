package irvine.oeis.a292;

import irvine.oeis.LambdaSequence;

/**
 * A292072 Main diagonal of A292068.
 * @author Gregory Morse
 */
public class A292072 extends LambdaSequence {

  /** Construct the sequence. */
  public A292072() {
    super(0, n -> new A292068().matrixElement(n, n));
  }
}
