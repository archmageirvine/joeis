package irvine.oeis.a358;

import irvine.math.predicate.Predicates;
import irvine.oeis.LimitedPartCountPartitions;

/**
 * A358008 Number of partitions of n into 8 distinct positive Fibonacci numbers (with a single type of 1).
 * @author Gregory Morse
 */
public class A358008 extends LimitedPartCountPartitions {

  /** Construct the sequence. */
  public A358008() {
    super(87, 8, 8, Predicates.FIBONACCI::is, true);
  }
}
