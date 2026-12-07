package irvine.oeis.a344;

import irvine.oeis.a341.A341258;
import irvine.oeis.base.BinaryWordRankSequence;

/**
 * A344960 Positions in A341258 of the binary complement of the n-th word in A341258.
 * @author Gregory Morse
 */
public class A344960 extends BinaryWordRankSequence {

  /** Construct the sequence. */
  public A344960() {
    super(A341258::words, Operation.COMPLEMENT);
  }
}
