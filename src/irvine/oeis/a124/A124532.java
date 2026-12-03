package irvine.oeis.a124;

import irvine.oeis.LambdaSequence;

/**
 * A124532 Row 2 of rectangular table A124530.
 * @author Gregory Morse
 */
public class A124532 extends LambdaSequence {

  /** Construct the sequence. */
  public A124532() {
    super(0, new A124530().row(2));
  }
}
