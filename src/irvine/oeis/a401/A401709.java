package irvine.oeis.a401;

import irvine.oeis.a000.A000203;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A401709 a(n) = sigma(n)/d, where d is the largest divisor d of sigma(n) that is relatively prime with n.
 * @author Gregory Morse
 */
public class A401709 extends PairTransformSequence {

  /** Construct the sequence. */
  public A401709() {
    super(1, new A000203(), new A401375(), (n, u, v) -> u.divide(v));
  }
}
