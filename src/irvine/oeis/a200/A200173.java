package irvine.oeis.a200;

import irvine.oeis.LambdaSequence;

/**
 * A200173 Column 4 of triangle A200171.
 * @author Gregory Morse
 */
public class A200173 extends LambdaSequence {

  /** Construct the sequence. */
  public A200173() {
    super(1, n -> A200171.entry(n + 3, 4));
  }
}
