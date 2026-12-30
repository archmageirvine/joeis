package irvine.oeis.a096;

import irvine.oeis.FilterPositionSequence;

/**
 * A096849 If f(x) = phi(sigma(x)) is iterated starting from these numbers, then the start-value never returns. These are the transient terms of this iteration. Never occur in terminal cycles.
 * @author Gregory Morse
 */
public class A096849 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A096849() {
    super(1, 1, new A096860(), t -> !t.isZero());
  }
}
