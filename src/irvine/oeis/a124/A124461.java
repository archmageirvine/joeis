package irvine.oeis.a124;

import irvine.oeis.LambdaSequence;

/**
 * A124461 Row 1 of rectangular table A124460; also equals the antidiagonal sums of table A124460.
 * @author Gregory Morse
 */
public class A124461 extends LambdaSequence {

  /** Construct the sequence. */
  public A124461() {
    super(0, new A124460().row(1));
  }
}
