package irvine.oeis.a124;

import irvine.oeis.LambdaSequence;

/**
 * A124543 Row 3 of rectangular table A124540; equals the self-convolution cube of A124533 (row 3 of table A124530).
 * @author Gregory Morse
 */
public class A124543 extends LambdaSequence {

  /** Construct the sequence. */
  public A124543() {
    super(0, new A124540().row(3));
  }
}
