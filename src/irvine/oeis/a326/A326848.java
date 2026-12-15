package irvine.oeis.a326;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A326848
 * @author Gregory Morse
 */
public class A326848 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A326848() {
    super(true, p -> (long) p[0] * p.length % sum(p) == 0);
  }
}
