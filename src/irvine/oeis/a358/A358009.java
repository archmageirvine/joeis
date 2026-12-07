package irvine.oeis.a358;

import irvine.math.predicate.Predicates;
import irvine.oeis.LimitedPartCountPartitions;

/**
 * A358009 Number of partitions of n into at most 4 distinct prime parts.
 * @author Gregory Morse
 */
public class A358009 extends LimitedPartCountPartitions {

  /** Construct the sequence. */
  public A358009() {
    super(0, 0, 4, Predicates.PRIME::is, true);
  }
}
