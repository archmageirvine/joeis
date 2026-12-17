package irvine.oeis.a363;

import irvine.oeis.PartMultiplicityStatistics;

/**
 * A363263 Number of integer partitions of n covering an initial interval of positive integers with a unique co-mode.
 * @author Gregory Morse
 */
public class A363263 extends PartMultiplicityStatistics {

  /** Construct the sequence. */
  public A363263() {
    super(0, false, p -> initial(p) && extremes(p, false) == 1);
  }
}
