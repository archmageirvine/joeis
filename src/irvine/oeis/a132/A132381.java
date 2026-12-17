package irvine.oeis.a132;

import irvine.math.predicate.Predicates;
import irvine.oeis.UniquePartPartitions;

/**
 * A132381 Number of partitions of n with exactly one prime number.
 * @author Gregory Morse
 */
public class A132381 extends UniquePartPartitions {

  /** Construct the sequence. */
  public A132381() {
    super(1, false, true, Predicates.PRIME::is);
  }
}
