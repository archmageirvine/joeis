package irvine.oeis.a379;

import irvine.oeis.a342.A342042;
import irvine.oeis.transform.NeighborStatisticSequence;

/**
 * A379904 Indices of local minima in A342042: numbers k such that A342042(k-1) &gt; A342042(k) &lt; A342042(k+1), for k &gt;= 2.
 * @author Gregory Morse
 */
public class A379904 extends NeighborStatisticSequence {

  /** Construct the sequence. */
  public A379904() {
    super(1, new A342042(), Statistic.MINIMUM_INDEX, true);
  }
}
