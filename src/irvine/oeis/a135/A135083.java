package irvine.oeis.a135;

import irvine.oeis.LambdaSequence;

/**
 * A135083 Column 2 of triangle A135080.
 * @author Gregory Morse
 */
public class A135083 extends LambdaSequence {

  /** Construct the sequence. */
  public A135083() {
    super(0, new A135080().column(2, 0));
  }
}
