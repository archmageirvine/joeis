package irvine.oeis.a347;

import irvine.math.predicate.Predicates;
import irvine.oeis.LimitedPartCountPartitions;

/**
 * A347664 Number of partitions of n into at most 6 nonprime parts.
 * @author Gregory Morse
 */
public class A347664 extends LimitedPartCountPartitions {

  /** Construct the sequence. */
  public A347664() {
    super(0, 0, 6, p -> !Predicates.PRIME.is(p), false);
  }
}
