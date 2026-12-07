package irvine.oeis.a251;

import irvine.oeis.a098.A098550;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A251102 a(n) = gcd(A098550(n+2), A098550(n)).
 * @author Gregory Morse
 */
public class A251102 extends PairTransformSequence {

  /** Construct the sequence. */
  public A251102() {
    super(1, new A098550(), new A098550().skip(2), (n, u, v) -> u.gcd(v));
  }
}
