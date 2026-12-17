package irvine.oeis.a379;

import irvine.math.predicate.Predicates;
import irvine.oeis.UniquePartPartitions;

/**
 * A379308 Number of integer partitions of n with a unique squarefree part.
 * @author Gregory Morse
 */
public class A379308 extends UniquePartPartitions {

  /** Construct the sequence. */
  public A379308() {
    super(0, false, false, Predicates.SQUARE_FREE::is);
  }
}
