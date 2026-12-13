package irvine.oeis.a381;

import irvine.oeis.LambdaSequence;

/**
 * A381576
 * @author Gregory Morse
 */
public class A381576 extends LambdaSequence {

  /** Construct the sequence. */
  public A381576() {
    super(2, n -> A381178.sortedFactorValues(n)[1]);
  }
}
