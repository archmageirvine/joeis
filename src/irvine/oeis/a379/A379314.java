package irvine.oeis.a379;

import irvine.math.predicate.Predicates;
import irvine.oeis.UniquePartPartitions;

/**
 * A379314 Number of integer partitions of n with a unique 1 or prime part.
 * @author Gregory Morse
 */
public class A379314 extends UniquePartPartitions {

  /** Construct the sequence. */
  public A379314() {
    super(0, false, false, k -> k == 1 || Predicates.PRIME.is(k));
  }
}
