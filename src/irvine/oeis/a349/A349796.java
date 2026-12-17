package irvine.oeis.a349;

import irvine.oeis.PartMultiplicityStatistics;

/**
 * A349796 Number of non-strict integer partitions of n with at least one part of odd multiplicity that is not the first or last.
 * @author Gregory Morse
 */
public class A349796 extends PartMultiplicityStatistics {

  /** Construct the sequence. */
  public A349796() {
    super(0, false, p -> !strict(p) && oddInterior(p));
  }
}
