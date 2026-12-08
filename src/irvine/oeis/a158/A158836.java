package irvine.oeis.a158;

import irvine.oeis.LambdaSequence;

/**
 * A158836 Column 0 of triangle A158835.
 * @author Gregory Morse
 */
public class A158836 extends LambdaSequence {

  /** Construct the sequence. */
  public A158836() {
    super(0, new A158835().column(0, 0));
  }
}
