package irvine.oeis.a247;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.FilterPositionSequence;

/**
 * A247974 Numbers k such that A247973(k+1) = A247973(k).
 * @author Gregory Morse
 */
public class A247974 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A247974() {
    super(1, 1, new DifferenceSequence(new A247973()), 0);
  }
}
