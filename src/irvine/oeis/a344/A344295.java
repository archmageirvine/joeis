package irvine.oeis.a344;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A344295 Heinz numbers of partitions of 2*n with at most n parts, none greater than 3, for some n.
 * @author Gregory Morse
 */
public class A344295 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A344295() {
    super(true, p -> p[0] <= 3 && (sum(p) & 1) == 0 && sum(p) >= 2L * p.length);
  }
}
