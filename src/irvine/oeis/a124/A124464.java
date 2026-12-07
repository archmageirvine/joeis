package irvine.oeis.a124;

import irvine.oeis.LambdaSequence;

/**
 * A124464 Row 4 of rectangular table A124460.
 * @author Gregory Morse
 */
public class A124464 extends LambdaSequence {

  /** Construct the sequence. */
  public A124464() {
    super(0, new A124460().row(4));
  }
}
