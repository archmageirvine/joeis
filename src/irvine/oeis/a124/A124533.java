package irvine.oeis.a124;

import irvine.oeis.LambdaSequence;

/**
 * A124533 Row 3 of rectangular table A124530.
 * @author Gregory Morse
 */
public class A124533 extends LambdaSequence {

  /** Construct the sequence. */
  public A124533() {
    super(0, new A124530().row(3));
  }
}
