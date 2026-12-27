package irvine.oeis.a348;

import irvine.oeis.gf.SignedSumSequence;

/**
 * A348639 Number of ways to express n in the form 1 +- 2 +- 3 ... +- n.
 * @author Gregory Morse
 */
public class A348639 extends SignedSumSequence {

  /** Construct the sequence. */
  public A348639() {
    super(1, k -> k, 1, true, n -> n);
  }
}
