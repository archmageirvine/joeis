package irvine.oeis.a368;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.BoundedPartSizePartitions;

/**
 * A368869 Number of partitions of n into prime parts not greater than sqrt(n).
 * @author Gregory Morse
 */
public class A368869 extends BoundedPartSizePartitions {

  /** Construct the sequence. */
  public A368869() {
    super(0, Functions.SQRT::i, Predicates.PRIME::is, true);
  }
}
