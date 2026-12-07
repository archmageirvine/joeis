package irvine.oeis.a124;

import irvine.oeis.LambdaSequence;

/**
 * A124565 Row 5 of table A124560; also, the self-convolution 5th power equals A124555, which is row 5 of table A124550.
 * A124550.
 * @author Gregory Morse
 */
public class A124565 extends LambdaSequence {

  /** Construct the sequence. */
  public A124565() {
    super(0, new A124560().row(5));
  }
}
