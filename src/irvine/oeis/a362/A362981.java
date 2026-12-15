package irvine.oeis.a362;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A362981
 * @author Gregory Morse
 */
public class A362981 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A362981() {
    super(true, p -> 2L * p[p.length - 1] >= p[0]);
  }
}
