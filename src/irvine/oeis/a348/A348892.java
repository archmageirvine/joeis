package irvine.oeis.a348;

import irvine.oeis.gf.SignedSumSequence;

/**
 * A348892 Number of solutions to +-1^3 +- 2^3 +- 3^3 +- ... +- n^3 = n.
 * @author Gregory Morse
 */
public class A348892 extends SignedSumSequence {

  /** Construct the sequence. */
  public A348892() {
    super(0, k -> k * k * k, 1, false, n -> n);
  }
}
