package irvine.oeis.a124;

import irvine.oeis.LambdaSequence;

/**
 * A124537 Main diagonal of rectangular table A124530.
 * @author Gregory Morse
 */
public class A124537 extends LambdaSequence {

  /** Construct the sequence. */
  public A124537() {
    super(0, new A124530().diagonal(0, 0));
  }
}
