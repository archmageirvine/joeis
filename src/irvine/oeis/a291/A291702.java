package irvine.oeis.a291;

import irvine.oeis.LambdaSequence;

/**
 * A291702 Main diagonal of A291701.
 * @author Gregory Morse
 */
public class A291702 extends LambdaSequence {

  /** Construct the sequence. */
  public A291702() {
    super(0, n -> new A291701().matrixElement(n, n));
  }
}
