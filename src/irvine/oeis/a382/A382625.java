package irvine.oeis.a382;

import irvine.oeis.transform.NeighborStatisticSequence;

/**
 * A382625 Split A382621 into runs of increasing elements. a(n) is the length of the n-th run.
 * @author Gregory Morse
 */
public class A382625 extends NeighborStatisticSequence {

  /** Construct the sequence. */
  public A382625() {
    super(1, new A382621(), Statistic.INCREASING_RUN);
  }
}
