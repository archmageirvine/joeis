package irvine.oeis.a124;

import irvine.oeis.LambdaSequence;

/**
 * A124545 Row 5 of rectangular table A124540; equals the self-convolution 5th power of A124535 (row 5 of table A124530).
 * A124530).
 * @author Gregory Morse
 */
public class A124545 extends LambdaSequence {

  /** Construct the sequence. */
  public A124545() {
    super(0, new A124540().row(5));
  }
}
