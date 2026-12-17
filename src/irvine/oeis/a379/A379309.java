package irvine.oeis.a379;

import irvine.math.predicate.Predicates;
import irvine.oeis.UniquePartPartitions;

/**
 * A379309 Number of strict integer partitions of n with a unique squarefree part.
 * @author Gregory Morse
 */
public class A379309 extends UniquePartPartitions {

  /** Construct the sequence. */
  public A379309() {
    super(0, true, false, Predicates.SQUARE_FREE::is);
  }
}
