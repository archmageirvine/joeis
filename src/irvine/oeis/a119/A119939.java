package irvine.oeis.a119;

import irvine.oeis.LambdaSequence;

/**
 * A119939 Main diagonal of triangle A119937.
 * @author Gregory Morse
 */
public class A119939 extends LambdaSequence {

  /** Construct the sequence. */
  public A119939() {
    super(2, n -> A119937.scaled(n, n - 1));
  }
}
