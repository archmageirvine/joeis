package irvine.oeis.a323;

import irvine.oeis.a306.RunAppendStatistics;

/**
 * A323481 Number of 1's in n-th generation of A306211.
 * @author Gregory Morse
 */
public class A323481 extends RunAppendStatistics {

  /** Construct the sequence. */
  public A323481() {
    super(1, Mode.ONES);
  }
}
