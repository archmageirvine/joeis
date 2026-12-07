package irvine.oeis.a369;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.BoundedPartSizePartitions;

/**
 * A369339 Number of partitions of n into triangular numbers not greater than sqrt(n).
 * @author Gregory Morse
 */
public class A369339 extends BoundedPartSizePartitions {

  /** Construct the sequence. */
  public A369339() {
    super(0, Functions.SQRT::i, Predicates.TRIANGULAR::is, true);
  }
}
