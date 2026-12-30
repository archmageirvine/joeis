package irvine.oeis.a342;

import irvine.math.predicate.Predicates;
import irvine.oeis.LimitedPartCountPartitions;

/**
 * A342247 Number of partitions of n into seven powers of 2.
 * @author Gregory Morse
 */
public class A342247 extends LimitedPartCountPartitions {

  /** Construct the sequence. */
  public A342247() {
    super(7, 7, 7, Predicates.POWER_OF_TWO::is, false);
  }
}
