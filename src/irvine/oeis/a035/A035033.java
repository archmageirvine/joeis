package irvine.oeis.a035;

import irvine.oeis.LargeDivisorCountSequence;

/**
 * A035033 Numbers k such that k &lt;= d(k)^2, where d() = number of divisors (A000005).
 * @author Georg Fischer
 */
public class A035033 extends LargeDivisorCountSequence {

  /** Construct the sequence. */
  public A035033() {
    super((k, t) -> k <= t * t);
  }
}
