package irvine.oeis.a358;

import irvine.math.predicate.Predicates;
import irvine.oeis.LimitedPartCountPartitions;

/**
 * A358639 Number of partitions of n into at most 3 distinct nonprime parts.
 * @author Gregory Morse
 */
public class A358639 extends LimitedPartCountPartitions {

  /** Construct the sequence. */
  public A358639() {
    super(0, 0, 3, p -> !Predicates.PRIME.is(p), true);
  }
}
