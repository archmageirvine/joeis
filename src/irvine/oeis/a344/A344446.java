package irvine.oeis.a344;

import irvine.math.predicate.Predicates;
import irvine.oeis.LimitedPartCountPartitions;

/**
 * A344446 Number of partitions of n into 3 semiprimes.
 * @author Gregory Morse
 */
public class A344446 extends LimitedPartCountPartitions {

  /** Construct the sequence. */
  public A344446() {
    super(0, 3, 3, Predicates.SEMIPRIME::is, false);
  }
}
