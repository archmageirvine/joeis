package irvine.oeis.a369;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.BoundedPartSizePartitions;

/**
 * A369219 Number of partitions of n into prime power parts (not including 1) not greater than sqrt(n).
 * @author Gregory Morse
 */
public class A369219 extends BoundedPartSizePartitions {

  /** Construct the sequence. */
  public A369219() {
    super(0, Functions.SQRT::i, Predicates.PRIME_POWER::is, true);
  }
}
