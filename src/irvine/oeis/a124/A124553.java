package irvine.oeis.a124;

import irvine.oeis.LambdaSequence;

/**
 * A124553 Row 3 of table A124550; also equals the self-convolution cube of A124563, which is row 3 of table A124560.
 * A124560.
 * @author Gregory Morse
 */
public class A124553 extends LambdaSequence {

  /** Construct the sequence. */
  public A124553() {
    super(0, new A124550().row(3));
  }
}
