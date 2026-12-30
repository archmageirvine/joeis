package irvine.oeis.a247;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.FilterPositionSequence;

/**
 * A247910 Numbers k such that A247908(k+1) = A247908(k) + 1.
 * @author Gregory Morse
 */
public class A247910 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A247910() {
    super(1, 1, new DifferenceSequence(new A247908()), 1);
  }
}
