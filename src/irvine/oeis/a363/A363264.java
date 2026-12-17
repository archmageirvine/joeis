package irvine.oeis.a363;

import irvine.oeis.PartMultiplicityStatistics;

/**
 * A363264 Number of integer partitions of n covering an initial interval of positive integers with a more than one co-mode.
 * @author Gregory Morse
 */
public class A363264 extends PartMultiplicityStatistics {

  /** Construct the sequence. */
  public A363264() {
    super(0, false, p -> initial(p) && extremes(p, false) > 1);
  }
}
