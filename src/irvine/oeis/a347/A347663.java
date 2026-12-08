package irvine.oeis.a347;

import irvine.math.predicate.Predicates;
import irvine.oeis.LimitedPartCountPartitions;

/**
 * A347663 Number of partitions of n into at most 5 nonprime parts.
 * @author Gregory Morse
 */
public class A347663 extends LimitedPartCountPartitions {

  /** Construct the sequence. */
  public A347663() {
    super(0, 0, 5, p -> !Predicates.PRIME.is(p), false);
  }
}
