package irvine.oeis.a124;

import irvine.oeis.LambdaSequence;

/**
 * A124563 Row 3 of table A124560; also, the self-convolution cube equals A124553, which is row 3 of table A124550.
 * @author Gregory Morse
 */
public class A124563 extends LambdaSequence {

  /** Construct the sequence. */
  public A124563() {
    super(0, new A124560().row(3));
  }
}
