package irvine.oeis.a292;

import irvine.oeis.LambdaSequence;

/**
 * A292167 Main diagonal of A292166.
 * @author Gregory Morse
 */
public class A292167 extends LambdaSequence {

  /** Construct the sequence. */
  public A292167() {
    super(0, n -> new A292166().matrixElement(n, n));
  }
}
