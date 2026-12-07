package irvine.oeis.a369;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.BoundedPartSizePartitions;

/**
 * A369218 Number of partitions of n into prime power parts (including 1) not greater than sqrt(n).
 * @author Gregory Morse
 */
public class A369218 extends BoundedPartSizePartitions {

  /** Construct the sequence. */
  public A369218() {
    super(0, Functions.SQRT::i, p -> p == 1 || Predicates.PRIME_POWER.is(p), true);
  }
}
