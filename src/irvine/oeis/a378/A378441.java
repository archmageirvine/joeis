package irvine.oeis.a378;

import irvine.oeis.FixedPointPositionSequence;

/**
 * A378441 Fixed points of A378226, where A378226 is XOR-Moebius transform of A318457, and A318457(n) = n XOR (sigma(n)-n).
 * @author Gregory Morse
 */
public class A378441 extends FixedPointPositionSequence {
  /** Construct the sequence. */
  public A378441() {
    super(1, new A378226(), 1);
  }
}
