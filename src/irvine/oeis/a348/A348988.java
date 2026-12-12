package irvine.oeis.a348;

import irvine.oeis.a000.A000203;
import irvine.oeis.a332.A332994;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A348988 Numerator of A332994(n) / sigma(n).
 * @author Gregory Morse
 */
public class A348988 extends PairTransformSequence {

  /** Construct the sequence. */
  public A348988() {
    super(1, new A000203(), new A332994(), (n, s, c) -> c.divide(s.gcd(c)));
  }
}
