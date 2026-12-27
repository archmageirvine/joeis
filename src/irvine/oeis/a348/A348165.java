package irvine.oeis.a348;

import irvine.oeis.gf.SignedSumSequence;

/**
 * A348165 Number of solutions to +-1^2 +- 2^2 +- 3^2 +- ... +- n^2 = n.
 * @author Gregory Morse
 */
public class A348165 extends SignedSumSequence {

  /** Construct the sequence. */
  public A348165() {
    super(0, k -> k * k, 1, false, n -> n);
  }
}
