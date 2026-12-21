package irvine.oeis.a367;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A367225 Numbers m without a divisor whose prime indices sum to bigomega(m).
 * @author Gregory Morse
 */
public class A367225 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A367225() {
    super(false, p -> !A367224.hasLengthSum(p));
  }
}
