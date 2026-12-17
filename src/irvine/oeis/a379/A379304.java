package irvine.oeis.a379;

import irvine.math.predicate.Predicates;
import irvine.oeis.UniquePartPartitions;

/**
 * A379304 Number of integer partitions of n with a unique prime part.
 * @author Gregory Morse
 */
public class A379304 extends UniquePartPartitions {

  /** Construct the sequence. */
  public A379304() {
    super(0, false, false, Predicates.PRIME::is);
  }
}
