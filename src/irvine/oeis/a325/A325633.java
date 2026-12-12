package irvine.oeis.a325;

import irvine.oeis.a009.A009194;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A325633 a(n) = gcd(A009194(n), A325634(n)) = gcd(A009194(n), A091255(n, sigma(n))).
 * @author Gregory Morse
 */
public class A325633 extends PairTransformSequence {

  /** Construct the sequence. */
  public A325633() {
    super(1, new A009194(), new A325634(), (k, u, v) -> u.gcd(v));
  }
}
