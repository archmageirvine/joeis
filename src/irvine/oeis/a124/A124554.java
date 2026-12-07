package irvine.oeis.a124;

import irvine.oeis.LambdaSequence;

/**
 * A124554 Row 4 of table A124550; also equals the self-convolution 4th power of A124564, which is row 4 of table A124560.
 * A124560.
 * @author Gregory Morse
 */
public class A124554 extends LambdaSequence {

  /** Construct the sequence. */
  public A124554() {
    super(0, new A124550().row(4));
  }
}
