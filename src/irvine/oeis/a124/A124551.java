package irvine.oeis.a124;

import irvine.oeis.LambdaSequence;

/**
 * A124551 Row 1 of tables A124550 and A124560; also equals the antidiagonal sums of table A124550.
 * @author Gregory Morse
 */
public class A124551 extends LambdaSequence {

  /** Construct the sequence. */
  public A124551() {
    super(0, new A124550().row(1));
  }
}
