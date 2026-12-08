package irvine.oeis.a233;

import irvine.oeis.LambdaSequence;

/**
 * A233534 Fourth column of triangle A233530.
 * @author Gregory Morse
 */
public class A233534 extends LambdaSequence {

  /** Construct the sequence. */
  public A233534() {
    super(1, new A233530().column(3, 1));
  }
}
