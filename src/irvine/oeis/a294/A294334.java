package irvine.oeis.a294;

import irvine.math.predicate.Predicates;
import irvine.oeis.PartDivisorPartitions;

/**
 * A294334 Number of partitions of n into triangular numbers dividing n.
 * @author Gregory Morse
 */
public class A294334 extends PartDivisorPartitions {

  /** Construct the sequence. */
  public A294334() {
    super(0, (n, d) -> Predicates.TRIANGULAR.is(d), Multiplicity.UNRESTRICTED);
  }
}
