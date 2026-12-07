package irvine.oeis.a368;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.BoundedPartSizePartitions;

/**
 * A368870 Number of partitions of n into nonprime parts not greater than sqrt(n).
 * @author Gregory Morse
 */
public class A368870 extends BoundedPartSizePartitions {

  /** Construct the sequence. */
  public A368870() {
    super(0, Functions.SQRT::i, p -> !Predicates.PRIME.is(p), true);
  }
}
