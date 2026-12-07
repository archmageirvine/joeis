package irvine.oeis.a174;

import irvine.oeis.LambdaSequence;

/**
 * A174486 Column 0 of triangle A174485.
 * @author Gregory Morse
 */
public class A174486 extends LambdaSequence {

  /** Construct the sequence. */
  public A174486() {
    super(0, new A174485().column(0, 0));
  }
}
