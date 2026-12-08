package irvine.oeis.a358;

import irvine.math.predicate.Predicates;
import irvine.oeis.LimitedPartCountPartitions;

/**
 * A358640 Number of partitions of n into at most 4 distinct nonprime parts.
 * @author Gregory Morse
 */
public class A358640 extends LimitedPartCountPartitions {

  /** Construct the sequence. */
  public A358640() {
    super(0, 0, 4, p -> !Predicates.PRIME.is(p), true);
  }
}
