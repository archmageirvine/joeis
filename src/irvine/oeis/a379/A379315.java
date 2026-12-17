package irvine.oeis.a379;

import irvine.math.predicate.Predicates;
import irvine.oeis.UniquePartPartitions;

/**
 * A379315 Number of strict integer partitions of n with a unique 1 or prime part.
 * @author Gregory Morse
 */
public class A379315 extends UniquePartPartitions {

  /** Construct the sequence. */
  public A379315() {
    super(0, true, false, k -> k == 1 || Predicates.PRIME.is(k));
  }
}
