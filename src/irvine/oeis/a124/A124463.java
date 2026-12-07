package irvine.oeis.a124;

import irvine.oeis.LambdaSequence;

/**
 * A124463 Row 3 of rectangular table A124460.
 * @author Gregory Morse
 */
public class A124463 extends LambdaSequence {

  /** Construct the sequence. */
  public A124463() {
    super(0, new A124460().row(3));
  }
}
