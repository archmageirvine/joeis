package irvine.oeis.a373;

import irvine.oeis.transform.SchreierSetStatistics;

/**
 * A373854 Row sums of A373556.
 * @author Gregory Morse
 */
public class A373854 extends SchreierSetStatistics {

  /** Construct the sequence. */
  public A373854() {
    super(Mode.SUM, true);
  }
}
