package irvine.oeis.a337;

import irvine.oeis.a336.A336957;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A337007 a(n) = gcd(b(n),b(n+1)), where b(n) = A336957(n).
 * @author Gregory Morse
 */
public class A337007 extends PairTransformSequence {

  /** Construct the sequence. */
  public A337007() {
    super(1, new A336957(), new A336957().skip(1), (n, u, v) -> u.gcd(v));
  }
}
