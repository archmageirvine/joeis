package irvine.oeis.a124;

import irvine.oeis.LambdaSequence;

/**
 * A124547 Main diagonal of rectangular table A124540.
 * @author Gregory Morse
 */
public class A124547 extends LambdaSequence {

  /** Construct the sequence. */
  public A124547() {
    super(0, new A124540().diagonal(0, 0));
  }
}
