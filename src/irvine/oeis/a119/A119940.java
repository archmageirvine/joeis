package irvine.oeis.a119;

import irvine.oeis.LambdaSequence;

/**
 * A119940 First column (n=1) of triangle A119937.
 * @author Gregory Morse
 */
public class A119940 extends LambdaSequence {

  /** Construct the sequence. */
  public A119940() {
    super(2, n -> A119937.scaled(n, 1));
  }
}
