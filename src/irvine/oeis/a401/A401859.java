package irvine.oeis.a401;

import irvine.oeis.a285.A285309;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A401859 Sum of the numbers k &lt; n not dividing n such that gcd(n,k) is not a square.
 * @author Gregory Morse
 */
public class A401859 extends PairTransformSequence {

  /** Construct the sequence. */
  public A401859() {
    super(1, new A401560(), new A285309(), (n, u, v) -> u.subtract(v));
  }
}
