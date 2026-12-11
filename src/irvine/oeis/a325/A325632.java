package irvine.oeis.a325;

import irvine.oeis.a000.A000027;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A325632 a(n) = gcd(n, A325634(n)) = gcd(n, A091255(n, sigma(n))).
 * @author Gregory Morse
 */
public class A325632 extends PairTransformSequence {

  /** Construct the sequence. */
  public A325632() {
    super(1, new A000027(), new A325634(), (k, u, v) -> u.gcd(v));
  }
}
