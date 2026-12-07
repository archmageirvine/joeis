package irvine.oeis.a124;

import irvine.oeis.LambdaSequence;

/**
 * A124462 Row 2 of rectangular table A124460.
 * @author Gregory Morse
 */
public class A124462 extends LambdaSequence {

  /** Construct the sequence. */
  public A124462() {
    super(0, new A124460().row(2));
  }
}
