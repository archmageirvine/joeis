package irvine.oeis.a124;

import irvine.oeis.LambdaSequence;

/**
 * A124566 Row 6 of table A124560; also, the self-convolution 6th power equals A124556, which is row 6 of table A124550.
 * A124550.
 * @author Gregory Morse
 */
public class A124566 extends LambdaSequence {

  /** Construct the sequence. */
  public A124566() {
    super(0, new A124560().row(6));
  }
}
