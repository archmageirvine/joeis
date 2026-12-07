package irvine.oeis.a124;

import irvine.oeis.LambdaSequence;

/**
 * A124544 Row 4 of rectangular table A124540; equals the self-convolution 4th power of A124534 (row 4 of table A124530).
 * A124530).
 * @author Gregory Morse
 */
public class A124544 extends LambdaSequence {

  /** Construct the sequence. */
  public A124544() {
    super(0, new A124540().row(4));
  }
}
