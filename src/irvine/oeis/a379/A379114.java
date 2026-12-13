package irvine.oeis.a379;

import irvine.oeis.FilterPositionSequence;

/**
 * A379114 Numbers k for which A379113(k) &gt; 1, i.e., k that have a proper unitary divisor d &gt; 1 such that A048720(A065621(sigma(d)),sigma(k/d)) is equal to sigma(k).
 * @author Gregory Morse
 */
public class A379114 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A379114() {
    super(1, 1, new A379113(), v -> !v.isOne());
  }
}
