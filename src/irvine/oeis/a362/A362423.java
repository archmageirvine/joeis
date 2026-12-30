package irvine.oeis.a362;

import irvine.math.predicate.Predicates;
import irvine.oeis.LimitedPartCountPartitions;

/**
 * A362423 Number of partitions of n into 3 perfect powers (A001597).
 * @author Gregory Morse
 */
public class A362423 extends LimitedPartCountPartitions {

  /** Construct the sequence. */
  public A362423() {
    super(0, 3, 3, k -> k == 1 || Predicates.POWER.is(k), false);
  }
}
