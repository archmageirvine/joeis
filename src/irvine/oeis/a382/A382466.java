package irvine.oeis.a382;

import irvine.oeis.transform.NeighborStatisticSequence;

/**
 * A382466 Split A382462 into runs of increasing elements. a(n) is the length of the n-th run.
 * @author Gregory Morse
 */
public class A382466 extends NeighborStatisticSequence {

  /** Construct the sequence. */
  public A382466() {
    super(1, new A382462(), Statistic.INCREASING_RUN);
  }
}
