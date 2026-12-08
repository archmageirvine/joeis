package irvine.oeis.a284;

import irvine.math.predicate.Predicates;
import irvine.oeis.PartDivisorPartitions;

/**
 * A284345 Number of partitions of n into squares dividing n.
 * @author Gregory Morse
 */
public class A284345 extends PartDivisorPartitions {

  /** Construct the sequence. */
  public A284345() {
    super(0, (n, d) -> Predicates.SQUARE.is(d), Multiplicity.UNRESTRICTED);
  }
}
