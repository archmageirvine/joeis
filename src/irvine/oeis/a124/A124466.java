package irvine.oeis.a124;

import irvine.oeis.LambdaSequence;

/**
 * A124466 Row 6 of rectangular table A124460.
 * @author Gregory Morse
 */
public class A124466 extends LambdaSequence {

  /** Construct the sequence. */
  public A124466() {
    super(0, new A124460().row(6));
  }
}
