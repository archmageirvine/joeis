package irvine.oeis.a367;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A367401 Numbers m such that bigomega(m) is not the sum of prime indices of any semiprime divisor of m.
 * @author Gregory Morse
 */
public class A367401 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A367401() {
    super(true, p -> !A367397.hasPair(p));
  }
}
