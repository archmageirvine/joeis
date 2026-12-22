package irvine.oeis.a379;

import irvine.oeis.a342.A342042;
import irvine.oeis.transform.NeighborStatisticSequence;

/**
 * A379901 Local maxima in A342042, in order of appearance: numbers m such that A342042(k-1) &lt; A342042(k) = m &gt; A342042(k+1), for k &gt;= 2.
 * @author Gregory Morse
 */
public class A379901 extends NeighborStatisticSequence {

  /** Construct the sequence. */
  public A379901() {
    super(1, new A342042(), Statistic.MAXIMUM);
  }
}
