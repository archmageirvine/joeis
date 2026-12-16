package irvine.oeis.a292;

import irvine.oeis.LambdaSequence;

/**
 * A292162 Main diagonal of A292160.
 * @author Gregory Morse
 */
public class A292162 extends LambdaSequence {

  /** Construct the sequence. */
  public A292162() {
    super(0, n -> new A292160().matrixElement(n, n));
  }
}
