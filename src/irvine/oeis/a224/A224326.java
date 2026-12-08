package irvine.oeis.a224;

import irvine.math.predicate.Predicates;
import irvine.oeis.LimitedPartCountPartitions;

/**
 * A224326 Number of partitions of n into 3 distinct triangular numbers.
 * @author Gregory Morse
 */
public class A224326 extends LimitedPartCountPartitions {

  /** Construct the sequence. */
  public A224326() {
    // The triangular part 0 can occur once without changing n.
    super(0, 2, 3, Predicates.TRIANGULAR::is, true);
  }
}
