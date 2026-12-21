package irvine.oeis.a362;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A362982 Heinz numbers of partitions such that 2*(least part) &lt; greatest part.
 * @author Gregory Morse
 */
public class A362982 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A362982() {
    super(false, p -> 2L * p[p.length - 1] < p[0]);
  }
}
