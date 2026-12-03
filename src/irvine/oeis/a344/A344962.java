package irvine.oeis.a344;

import irvine.oeis.a341.A341258;
import irvine.oeis.base.BinaryWordRankSequence;

/**
 * A344962 a(n) is the position in A341258 of the reversal of the n-th word in A341258.
 * @author Gregory Morse
 */
public class A344962 extends BinaryWordRankSequence {

  /** Construct the sequence. */
  public A344962() {
    super(A341258::words, Operation.REVERSAL);
  }
}
