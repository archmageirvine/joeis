package irvine.oeis.a369;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.BoundedPartSizePartitions;

/**
 * A369217 Number of partitions of n into squarefree parts not greater than sqrt(n).
 * @author Gregory Morse
 */
public class A369217 extends BoundedPartSizePartitions {

  /** Construct the sequence. */
  public A369217() {
    super(0, Functions.SQRT::i, Predicates.SQUARE_FREE::is, true);
  }
}
