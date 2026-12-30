package irvine.oeis.a247;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.FilterPositionSequence;

/**
 * A247913 Numbers k such that A247911(k+1) = A247911(k) + 1.
 * @author Gregory Morse
 */
public class A247913 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A247913() {
    super(1, 1, new DifferenceSequence(new A247911()), 1);
  }
}
