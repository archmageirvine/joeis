package irvine.oeis.a247;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.FilterPositionSequence;

/**
 * A247972 Numbers k such that A247971(k+1) = A247971(k).
 * @author Gregory Morse
 */
public class A247972 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A247972() {
    super(1, 1, new DifferenceSequence(new A247971()), 0);
  }
}
