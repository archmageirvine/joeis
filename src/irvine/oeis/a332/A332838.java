package irvine.oeis.a332;

import irvine.oeis.LargeDivisorCountSequence;

/**
 * A332838 Numbers k such that -tau(k)^2 == tau(k) mod k where tau = A000005.
 * @author Georg Fischer
 */
public class A332838 extends LargeDivisorCountSequence {

  /** Construct the sequence. */
  public A332838() {
    super((k, t) -> t * (t + 1) % k == 0);
  }
}
