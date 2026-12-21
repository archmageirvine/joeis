package irvine.oeis.a119;

import irvine.oeis.LambdaSequence;

/**
 * A119941 Second column (n=2) of triangle A119937.
 * @author Gregory Morse
 */
public class A119941 extends LambdaSequence {

  /** Construct the sequence. */
  public A119941() {
    super(3, n -> A119937.scaled(n, 2));
  }
}
