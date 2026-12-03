package irvine.oeis.a124;

import irvine.oeis.LambdaSequence;

/**
 * A124465 Row 5 of rectangular table A124460.
 * @author Gregory Morse
 */
public class A124465 extends LambdaSequence {

  /** Construct the sequence. */
  public A124465() {
    super(0, new A124460().row(5));
  }
}
