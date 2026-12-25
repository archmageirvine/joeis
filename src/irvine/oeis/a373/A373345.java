package irvine.oeis.a373;

import irvine.oeis.transform.SchreierSetStatistics;

/**
 * A373345 Irregular triangle read by rows where row n lists (in decreasing order) the elements of the Schreier set encoded by A371176(n).
 * @author Gregory Morse
 */
public class A373345 extends SchreierSetStatistics {

  /** Construct the sequence. */
  public A373345() {
    super(Mode.DESCENDING, false);
  }
}
