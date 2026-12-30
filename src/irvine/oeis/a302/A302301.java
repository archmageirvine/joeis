package irvine.oeis.a302;

import irvine.math.predicate.Predicates;
import irvine.oeis.LimitedPartCountPartitions;

/**
 * A302301 Number of ways to write n as a sum of two distinct semiprimes.
 * @author Gregory Morse
 */
public class A302301 extends LimitedPartCountPartitions {

  /** Construct the sequence. */
  public A302301() {
    super(0, 2, 2, Predicates.SEMIPRIME::is, true);
  }
}
