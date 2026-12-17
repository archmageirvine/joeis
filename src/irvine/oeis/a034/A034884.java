package irvine.oeis.a034;

import irvine.oeis.LargeDivisorCountSequence;

/**
 * A034884 Numbers k such that k &lt; d(k)^2, where d(k) = A000005(k).
 * @author Georg Fischer
 */
public class A034884 extends LargeDivisorCountSequence {

  /** Construct the sequence. */
  public A034884() {
    super((k, t) -> k < t * t);
  }
}
