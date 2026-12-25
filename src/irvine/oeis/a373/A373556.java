package irvine.oeis.a373;

import irvine.oeis.transform.SchreierSetStatistics;

/**
 * A373556 Irregular triangle read by rows: T(1,1) = 1 and, for n &gt;= 2, row n lists (in decreasing order) the elements of the maximal Schreier set encoded by 2*A355489(n-1).
 * @author Gregory Morse
 */
public class A373556 extends SchreierSetStatistics {

  /** Construct the sequence. */
  public A373556() {
    super(Mode.DESCENDING, true);
  }
}
