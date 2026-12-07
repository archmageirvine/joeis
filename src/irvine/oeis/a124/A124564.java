package irvine.oeis.a124;

import irvine.oeis.LambdaSequence;

/**
 * A124564 Row 4 of table A124560; also, the self-convolution 4th power equals A124554, which is row 4 of table A124550.
 * A124550.
 * @author Gregory Morse
 */
public class A124564 extends LambdaSequence {

  /** Construct the sequence. */
  public A124564() {
    super(0, new A124560().row(4));
  }
}
