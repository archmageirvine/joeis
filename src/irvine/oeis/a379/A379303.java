package irvine.oeis.a379;

import irvine.math.predicate.Predicates;
import irvine.oeis.UniquePartPartitions;

/**
 * A379303 Number of strict integer partitions of n with a unique composite part.
 * @author Gregory Morse
 */
public class A379303 extends UniquePartPartitions {

  /** Construct the sequence. */
  public A379303() {
    super(0, true, false, k -> k > 1 && !Predicates.PRIME.is(k));
  }
}
