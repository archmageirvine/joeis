package irvine.oeis.a123;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a119.A119682;

/**
 * A123944 Numbers k such that A120301(k) differs from A058313(k).
 * @author Gregory Morse
 */
public class A123944 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A123944() {
    // The absolute matrix sum is ceil(k/2) times the alternating harmonic sum.
    // Its numerator changes precisely when the denominator cannot absorb that factor.
    super(1, 1, new A119682(false, 1), (k, den) -> den.mod((k + 1L) / 2) != 0);
  }
}
