package irvine.oeis.a124;

import irvine.oeis.LambdaSequence;

/**
 * A124531 Row 1 of rectangular table A124530.
 * @author Gregory Morse
 */
public class A124531 extends LambdaSequence {

  /** Construct the sequence. */
  public A124531() {
    super(0, new A124530().row(1));
  }
}
