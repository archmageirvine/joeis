package irvine.oeis.a124;

import irvine.oeis.LambdaSequence;

/**
 * A124561 Antidiagonal sums of rectangular table A124560.
 * @author Gregory Morse
 */
public class A124561 extends LambdaSequence {

  /** Construct the sequence. */
  public A124561() {
    super(0, new A124560()::antidiagonalSum);
  }
}
