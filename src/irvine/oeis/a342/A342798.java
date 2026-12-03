package irvine.oeis.a342;

import irvine.oeis.base.BinaryWordRankSequence;

/**
 * A342798 Positions in A342753 of the reversal of the n-th word in A342753.
 * @author Gregory Morse
 */
public class A342798 extends BinaryWordRankSequence {

  /** Construct the sequence. */
  public A342798() {
    super(A342753::words, Operation.REVERSAL);
  }
}
