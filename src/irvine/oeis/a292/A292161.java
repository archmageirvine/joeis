package irvine.oeis.a292;

import irvine.oeis.LambdaSequence;

/**
 * A292161 Main diagonal of A292159.
 * @author Gregory Morse
 */
public class A292161 extends LambdaSequence {

  /** Construct the sequence. */
  public A292161() {
    super(0, n -> new A292159().matrixElement(n, n));
  }
}
