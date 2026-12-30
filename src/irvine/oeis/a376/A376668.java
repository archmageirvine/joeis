package irvine.oeis.a376;

import irvine.oeis.FilterPositionSequence;

/**
 * A376668 Positive integers that do not appear more than once in the same row of A036038 (or A078760), i.e., numbers m such that A376663(m) = 1.
 * @author Gregory Morse
 */
public class A376668 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A376668() {
    super(1, 1, new A376663(), 1);
  }
}
