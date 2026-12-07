package irvine.oeis.a174;

import irvine.oeis.LambdaSequence;

/**
 * A174489 Column 3 of triangle A174485.
 * @author Gregory Morse
 */
public class A174489 extends LambdaSequence {

  /** Construct the sequence. */
  public A174489() {
    super(0, new A174485().column(3, 0));
  }
}
