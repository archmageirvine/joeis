package irvine.oeis.a373;

import irvine.oeis.transform.SchreierSetStatistics;

/**
 * A373359 Irregular triangle read by rows where row n lists (in increasing order) the elements of the Schreier set encoded by A371176(n).
 * @author Gregory Morse
 */
public class A373359 extends SchreierSetStatistics {

  /** Construct the sequence. */
  public A373359() {
    super(Mode.ASCENDING, false);
  }
}
