package irvine.oeis.a124;

import irvine.oeis.LambdaSequence;

/**
 * A124546 Row 6 of rectangular table A124540; equals the self-convolution 6th power of A124536 (row 6 of table A124530).
 * A124530).
 * @author Gregory Morse
 */
public class A124546 extends LambdaSequence {

  /** Construct the sequence. */
  public A124546() {
    super(0, new A124540().row(6));
  }
}
