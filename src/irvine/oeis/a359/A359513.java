package irvine.oeis.a359;

import irvine.math.predicate.Predicates;
import irvine.oeis.LimitedPartCountPartitions;

/**
 * A359513 Number of partitions of n into at most 4 positive Fibonacci numbers (with a single type of 1).
 * @author Gregory Morse
 */
public class A359513 extends LimitedPartCountPartitions {

  /** Construct the sequence. */
  public A359513() {
    super(0, 0, 4, Predicates.FIBONACCI::is, false);
  }
}
