package irvine.oeis.a373;

import irvine.oeis.transform.SchreierSetStatistics;

/**
 * A373346 Row sums of A373345.
 * @author Gregory Morse
 */
public class A373346 extends SchreierSetStatistics {

  /** Construct the sequence. */
  public A373346() {
    super(Mode.SUM, false);
  }
}
