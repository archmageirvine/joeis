package irvine.oeis.a379;

import irvine.math.predicate.Predicates;
import irvine.oeis.UniquePartPartitions;

/**
 * A379302 Number of integer partitions of n with a unique composite part.
 * @author Gregory Morse
 */
public class A379302 extends UniquePartPartitions {

  /** Construct the sequence. */
  public A379302() {
    super(0, false, false, k -> k > 1 && !Predicates.PRIME.is(k));
  }
}
