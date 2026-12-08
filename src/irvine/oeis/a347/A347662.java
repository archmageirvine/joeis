package irvine.oeis.a347;

import irvine.math.predicate.Predicates;
import irvine.oeis.LimitedPartCountPartitions;

/**
 * A347662 Number of partitions of n into at most 4 nonprime parts.
 * @author Gregory Morse
 */
public class A347662 extends LimitedPartCountPartitions {

  /** Construct the sequence. */
  public A347662() {
    super(0, 0, 4, p -> !Predicates.PRIME.is(p), false);
  }
}
