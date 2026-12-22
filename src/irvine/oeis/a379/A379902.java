package irvine.oeis.a379;

import irvine.oeis.a342.A342042;
import irvine.oeis.transform.NeighborStatisticSequence;

/**
 * A379902 Indices of local maxima in A342042: numbers k such that A342042(k-1) &lt; A342042(k) &gt; A342042(k+1), for k &gt;= 2.
 * @author Gregory Morse
 */
public class A379902 extends NeighborStatisticSequence {

  /** Construct the sequence. */
  public A379902() {
    super(1, new A342042(), Statistic.MAXIMUM_INDEX);
  }
}
