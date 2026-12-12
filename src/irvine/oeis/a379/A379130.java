package irvine.oeis.a379;

import irvine.oeis.LambdaSequence;

/**
 * A379130
 * @author Gregory Morse
 */
public class A379130 extends LambdaSequence {

  /** Construct the sequence. */
  public A379130() {
    super(1, n -> A379113.count(n, false));
  }
}
