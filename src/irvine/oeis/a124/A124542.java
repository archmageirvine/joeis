package irvine.oeis.a124;

import irvine.oeis.LambdaSequence;

/**
 * A124542 Row 2 of rectangular table A124540; equals the self-convolution of A124532 (row 2 of table A124530).
 * @author Gregory Morse
 */
public class A124542 extends LambdaSequence {

  /** Construct the sequence. */
  public A124542() {
    super(0, new A124540().row(2));
  }
}
