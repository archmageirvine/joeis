package irvine.oeis.a323;

import irvine.oeis.a306.RunAppendStatistics;

/**
 * A323480 Irregular triangle read by rows: T(n,k) (n&gt;=1) = number of runs of length k (k&gt;=1) in n-th generation of A306211.
 * generation of A306211.
 * @author Gregory Morse
 */
public class A323480 extends RunAppendStatistics {

  /** Construct the sequence. */
  public A323480() {
    super(1, Mode.RUNS);
  }
}
