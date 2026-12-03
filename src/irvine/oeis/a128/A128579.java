package irvine.oeis.a128;

import irvine.oeis.LambdaSequence;

/**
 * A128579 Antidiagonal sums of table A128570.
 * @author Gregory Morse
 */
public class A128579 extends LambdaSequence {

  /** Construct the sequence. */
  public A128579() {
    super(0, new A128570()::antidiagonalSum);
  }
}
