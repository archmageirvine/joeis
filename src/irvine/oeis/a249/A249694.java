package irvine.oeis.a249;

import irvine.oeis.a084.A084937;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A249694 a(n) = gcd(A084937(n), A084937(n+3)).
 * @author Gregory Morse
 */
public class A249694 extends PairTransformSequence {

  /** Construct the sequence. */
  public A249694() {
    super(1, new A084937(), new A084937().skip(3), (n, u, v) -> u.gcd(v));
  }
}
