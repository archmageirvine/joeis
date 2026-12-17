package irvine.oeis.a379;

import irvine.math.predicate.Predicates;
import irvine.oeis.UniquePartPartitions;

/**
 * A379305 Number of strict integer partitions of n with a unique prime part.
 * @author Gregory Morse
 */
public class A379305 extends UniquePartPartitions {

  /** Construct the sequence. */
  public A379305() {
    super(0, true, false, Predicates.PRIME::is);
  }
}
