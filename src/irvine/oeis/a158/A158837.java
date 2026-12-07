package irvine.oeis.a158;

import irvine.oeis.LambdaSequence;

/**
 * A158837 Column 1 of triangle A158835.
 * @author Gregory Morse
 */
public class A158837 extends LambdaSequence {

  /** Construct the sequence. */
  public A158837() {
    super(0, new A158835().column(1, 0));
  }
}
