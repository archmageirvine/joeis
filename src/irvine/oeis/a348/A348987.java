package irvine.oeis.a348;

import irvine.oeis.a000.A000203;
import irvine.oeis.a332.A332994;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A348987 a(n) = gcd(sigma(n), A332994(n)).
 * @author Gregory Morse
 */
public class A348987 extends PairTransformSequence {

  /** Construct the sequence. */
  public A348987() {
    super(1, new A000203(), new A332994(), (n, s, c) -> s.gcd(c));
  }
}
