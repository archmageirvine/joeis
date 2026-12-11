package irvine.oeis.a265;

import irvine.oeis.a036.A036987;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A265754 Reduced frequency counts for A004001: a(n) = A265332(n+1) - A036987(n).
 * @author Gregory Morse
 */
public class A265754 extends PairTransformSequence {

  /** Construct the sequence. */
  public A265754() {
    super(1, new A036987().skip(), new A265332().skip(), (n, u, v) -> v.subtract(u));
  }
}
