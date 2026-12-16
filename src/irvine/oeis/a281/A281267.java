package irvine.oeis.a281;

import irvine.oeis.LambdaSequence;
import irvine.oeis.a276.A276554;

/**
 * A281267 Main diagonal of A276554.
 * @author Gregory Morse
 */
public class A281267 extends LambdaSequence {

  /** Construct the sequence. */
  public A281267() {
    super(0, n -> new A276554().matrixElement(n, n));
  }
}
