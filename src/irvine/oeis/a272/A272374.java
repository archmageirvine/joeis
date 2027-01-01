package irvine.oeis.a272;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a187.A187202;

/**
 * A272374 Numbers n such that A187202(n) is &lt;= 0.
 * @author Gregory Morse
 */
public class A272374 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A272374() {
    super(1, 1, new A187202(), v -> v.signum() <= 0);
  }
}
