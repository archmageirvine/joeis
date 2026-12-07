package irvine.oeis.a124;

import irvine.oeis.LambdaSequence;

/**
 * A124552 Row 2 of table A124550; also equals the self-convolution square of A124562, which is row 2 of table A124560.
 * A124560.
 * @author Gregory Morse
 */
public class A124552 extends LambdaSequence {

  /** Construct the sequence. */
  public A124552() {
    super(0, new A124550().row(2));
  }
}
