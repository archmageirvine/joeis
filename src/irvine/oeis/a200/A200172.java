package irvine.oeis.a200;

import irvine.oeis.LambdaSequence;

/**
 * A200172 Column 3 of triangle A200171.
 * @author Gregory Morse
 */
public class A200172 extends LambdaSequence {

  /** Construct the sequence. */
  public A200172() {
    super(1, n -> A200171.entry(n + 2, 3));
  }
}
