package irvine.oeis.a248;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.FilterPositionSequence;

/**
 * A248185 Numbers k such that A248183(k+1) = A248183(k) + 1.
 * @author Gregory Morse
 */
public class A248185 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A248185() {
    super(1, 1, new DifferenceSequence(new A248183()), 1);
  }
}
