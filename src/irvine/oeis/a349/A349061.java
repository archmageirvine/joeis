package irvine.oeis.a349;

import irvine.oeis.PartMultiplicityStatistics;

/**
 * A349061 Number of integer partitions of n with at least one part of odd multiplicity that is not the first or last.
 * @author Gregory Morse
 */
public class A349061 extends PartMultiplicityStatistics {

  /** Construct the sequence. */
  public A349061() {
    super(0, false, p -> oddInterior(p));
  }
}
