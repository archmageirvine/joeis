package irvine.oeis.a233;

import irvine.oeis.LambdaSequence;

/**
 * A233533 Third column of triangle A233530.
 * @author Gregory Morse
 */
public class A233533 extends LambdaSequence {

  /** Construct the sequence. */
  public A233533() {
    super(1, new A233530().column(2, 1));
  }
}
