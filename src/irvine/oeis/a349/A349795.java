package irvine.oeis.a349;

import irvine.oeis.PartMultiplicityStatistics;

/**
 * A349795 Number of non-strict integer partitions of n that are constant or whose part multiplicities, except possibly the first and last, are all even.
 * @author Gregory Morse
 */
public class A349795 extends PartMultiplicityStatistics {

  /** Construct the sequence. */
  public A349795() {
    super(0, false, p -> !strict(p) && !oddInterior(p));
  }
}
