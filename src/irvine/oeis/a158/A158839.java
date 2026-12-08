package irvine.oeis.a158;

import irvine.oeis.LambdaSequence;

/**
 * A158839 Column 3 of triangle A158835.
 * @author Gregory Morse
 */
public class A158839 extends LambdaSequence {

  /** Construct the sequence. */
  public A158839() {
    super(0, new A158835().column(3, 0));
  }
}
