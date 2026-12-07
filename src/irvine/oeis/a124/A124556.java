package irvine.oeis.a124;

import irvine.oeis.LambdaSequence;

/**
 * A124556 Row 6 of table A124550; also equals the self-convolution 6th power of A124566, which is row 6 of table A124560.
 * A124560.
 * @author Gregory Morse
 */
public class A124556 extends LambdaSequence {

  /** Construct the sequence. */
  public A124556() {
    super(0, new A124550().row(6));
  }
}
