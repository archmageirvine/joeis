package irvine.oeis.a362;

import irvine.math.predicate.Predicates;
import irvine.oeis.LimitedPartCountPartitions;

/**
 * A362424 Number of partitions of n into 2 distinct perfect powers (A001597).
 * @author Gregory Morse
 */
public class A362424 extends LimitedPartCountPartitions {

  /** Construct the sequence. */
  public A362424() {
    super(0, 2, 2, k -> k == 1 || Predicates.POWER.is(k), true);
  }
}
