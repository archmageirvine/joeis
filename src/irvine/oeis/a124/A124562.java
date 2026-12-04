package irvine.oeis.a124;

import irvine.oeis.LambdaSequence;

/**
 * A124562 Row 2 of table A124560; also, the self-convolution square equals A124552, which is row 2 of table A124550.
 * A124550.
 * @author Gregory Morse
 */
public class A124562 extends LambdaSequence {

  /** Construct the sequence. */
  public A124562() {
    super(0, new A124560().row(2));
  }
}
