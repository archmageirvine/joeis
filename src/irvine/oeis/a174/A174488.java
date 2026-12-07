package irvine.oeis.a174;

import irvine.oeis.LambdaSequence;

/**
 * A174488 Column 2 of triangle A174485.
 * @author Gregory Morse
 */
public class A174488 extends LambdaSequence {

  /** Construct the sequence. */
  public A174488() {
    super(0, new A174485().column(2, 0));
  }
}
