package irvine.oeis.a119;

import irvine.oeis.LambdaSequence;

/**
 * A119942 Third column (n=3) of triangle A119937.
 * @author Gregory Morse
 */
public class A119942 extends LambdaSequence {

  /** Construct the sequence. */
  public A119942() {
    super(4, n -> A119937.scaled(n, 3));
  }
}
