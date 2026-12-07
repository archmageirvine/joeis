package irvine.oeis.a344;

import irvine.oeis.a342.A342910;
import irvine.oeis.base.BinaryWordRankSequence;

/**
 * A344169 Positions in A342910 of the reversal of the n-th word in A342910.
 * @author Gregory Morse
 */
public class A344169 extends BinaryWordRankSequence {

  /** Construct the sequence. */
  public A344169() {
    super(A342910::words, Operation.REVERSAL);
  }
}
