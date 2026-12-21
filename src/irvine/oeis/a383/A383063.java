package irvine.oeis.a383;

import irvine.oeis.transform.NeighborStatisticSequence;

/**
 * A383063 Split A383059 into runs of increasing elements. a(n) is the length of the n-th run.
 * @author Gregory Morse
 */
public class A383063 extends NeighborStatisticSequence {

  /** Construct the sequence. */
  public A383063() {
    super(1, new A383059(), Statistic.INCREASING_RUN);
  }
}
