package irvine.oeis.a292;

import irvine.oeis.gf.SignedSumSequence;

/**
 * A292496 Number of solutions to +- 1^2 +- 3^2 +- 5^2 +- 7^2 +- ... +- (4*n-1)^2 = 0.
 * @author Gregory Morse
 */
public class A292496 extends SignedSumSequence {

  /** Construct the sequence. */
  public A292496() {
    super(0, k -> (2 * k - 1) * (2 * k - 1), 2, false, n -> 0);
  }
}
