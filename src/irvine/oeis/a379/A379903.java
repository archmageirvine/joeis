package irvine.oeis.a379;

import irvine.oeis.a342.A342042;
import irvine.oeis.transform.NeighborStatisticSequence;

/**
 * A379903 Local minima in A342042, in order of appearance: numbers m such that A342042(k-1) &gt; A342042(k) = m &lt; A342042(k+1), for k &gt;= 2.
 * @author Gregory Morse
 */
public class A379903 extends NeighborStatisticSequence {

  /** Construct the sequence. */
  public A379903() {
    super(1, new A342042(), Statistic.MINIMUM, true);
  }
}
