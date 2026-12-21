package irvine.oeis.a119;

import irvine.oeis.LambdaSequence;

/**
 * A119943 Fourth column (n=4) of triangle A119937.
 * @author Gregory Morse
 */
public class A119943 extends LambdaSequence {

  /** Construct the sequence. */
  public A119943() {
    super(5, n -> A119937.scaled(n, 4));
  }
}
