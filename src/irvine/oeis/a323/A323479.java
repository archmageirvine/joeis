package irvine.oeis.a323;

import irvine.oeis.a306.RunAppendStatistics;

/**
 * A323479 Irregular triangle read by rows: T(n,k) (n&gt;=1) = number of occurrences of k in n-th generation of A306211.
 * A306211.
 * @author Gregory Morse
 */
public class A323479 extends RunAppendStatistics {

  /** Construct the sequence. */
  public A323479() {
    super(1, Mode.SYMBOLS);
  }
}
