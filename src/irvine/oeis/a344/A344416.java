package irvine.oeis.a344;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A344416
 * @author Gregory Morse
 */
public class A344416 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A344416() {
    super(false, p -> (sum(p) & 1) == 0 && sum(p) <= 2L * p[0]);
  }
}
