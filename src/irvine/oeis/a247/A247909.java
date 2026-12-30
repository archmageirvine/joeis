package irvine.oeis.a247;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.FilterPositionSequence;

/**
 * A247909 Numbers k such that A247908(k+1) = A247908(k).
 * @author Gregory Morse
 */
public class A247909 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A247909() {
    super(1, 1, new DifferenceSequence(new A247908()), 0);
  }
}
