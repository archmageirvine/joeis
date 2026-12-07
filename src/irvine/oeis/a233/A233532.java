package irvine.oeis.a233;

import irvine.oeis.LambdaSequence;

/**
 * A233532 Second column of triangle A233530.
 * @author Gregory Morse
 */
public class A233532 extends LambdaSequence {

  /** Construct the sequence. */
  public A233532() {
    super(1, new A233530().column(1, 1));
  }
}
