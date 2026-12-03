package irvine.oeis.a124;

import irvine.oeis.LambdaSequence;

/**
 * A124467 Main diagonal of rectangular table A124460.
 * @author Gregory Morse
 */
public class A124467 extends LambdaSequence {

  /** Construct the sequence. */
  public A124467() {
    super(0, new A124460().diagonal(0, 0));
  }
}
