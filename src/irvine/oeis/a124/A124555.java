package irvine.oeis.a124;

import irvine.oeis.LambdaSequence;

/**
 * A124555 Row 5 of table A124550; also equals the self-convolution 5th power of A124565, which is row 5 of table A124560.
 * A124560.
 * @author Gregory Morse
 */
public class A124555 extends LambdaSequence {

  /** Construct the sequence. */
  public A124555() {
    super(0, new A124550().row(5));
  }
}
