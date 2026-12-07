package irvine.oeis.a124;

import irvine.oeis.LambdaSequence;

/**
 * A124468 Secondary diagonal of rectangular table A124460.
 * @author Gregory Morse
 */
public class A124468 extends LambdaSequence {

  /** Construct the sequence. */
  public A124468() {
    super(0, new A124460().diagonal(1, 0));
  }
}
