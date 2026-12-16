package irvine.oeis.a281;

import irvine.oeis.LambdaSequence;
import irvine.oeis.a284.A284993;

/**
 * A281268 Main diagonal of A284993.
 * @author Gregory Morse
 */
public class A281268 extends LambdaSequence {

  /** Construct the sequence. */
  public A281268() {
    super(0, n -> new A284993().matrixElement(n, n));
  }
}
