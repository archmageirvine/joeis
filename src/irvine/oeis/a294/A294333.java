package irvine.oeis.a294;

import irvine.math.predicate.Predicates;
import irvine.oeis.PartDivisorPartitions;

/**
 * A294333 Number of partitions of n into cubes dividing n.
 * @author Gregory Morse
 */
public class A294333 extends PartDivisorPartitions {

  /** Construct the sequence. */
  public A294333() {
    super(0, (n, d) -> Predicates.CUBE.is(d), Multiplicity.UNRESTRICTED);
  }
}
