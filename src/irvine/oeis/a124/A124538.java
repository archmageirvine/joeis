package irvine.oeis.a124;

import irvine.oeis.LambdaSequence;

/**
 * A124538 Antidiagonal sums of rectangular table A124530.
 * @author Gregory Morse
 */
public class A124538 extends LambdaSequence {

  /** Construct the sequence. */
  public A124538() {
    super(0, new A124530()::antidiagonalSum);
  }
}
