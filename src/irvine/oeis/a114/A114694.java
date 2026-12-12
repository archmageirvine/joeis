package irvine.oeis.a114;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a055.A055081;

/**
 * A114694 Numbers n such that A055081(n) = A055081(n+1).
 * @author Gregory Morse
 */
public class A114694 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A114694() {
    super(1, 1, new DifferenceSequence(1, new A055081()), ZERO);
  }
}
