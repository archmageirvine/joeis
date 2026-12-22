package irvine.oeis.a382;

import irvine.oeis.transform.NeighborStatisticSequence;

/**
 * A382939 Split A382935 into runs of increasing elements. a(n) is the length of the n-th run.
 * @author Gregory Morse
 */
public class A382939 extends NeighborStatisticSequence {

  /** Construct the sequence. */
  public A382939() {
    super(1, new A382935(), Statistic.INCREASING_RUN);
  }
}
