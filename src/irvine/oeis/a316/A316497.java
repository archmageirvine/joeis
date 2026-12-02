package irvine.oeis.a316;

import irvine.oeis.a081.A081939;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A316497 a(n) = gcd(A081939(n), A081939(n+1)).
 * @author Gregory Morse
 */
public class A316497 extends PairTransformSequence {

  /** Construct the sequence. */
  public A316497() {
    super(1, new A081939(), new A081939().skip(1), (n, u, v) -> u.gcd(v));
  }
}
