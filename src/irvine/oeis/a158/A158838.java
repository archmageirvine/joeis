package irvine.oeis.a158;

import irvine.oeis.LambdaSequence;

/**
 * A158838 Column 2 of triangle A158835.
 * @author Gregory Morse
 */
public class A158838 extends LambdaSequence {

  /** Construct the sequence. */
  public A158838() {
    super(0, new A158835().column(2, 0));
  }
}
