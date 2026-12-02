package irvine.oeis.a402;

import irvine.oeis.a034.A034444;
import irvine.oeis.a244.A244963;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A402379 a(n) = Sum_{d|n} d^(1 - mu(n/d)^2).
 * @author Gregory Morse
 */
public class A402379 extends PairTransformSequence {

  /** Construct the sequence. */
  public A402379() {
    super(1, new A244963(), new A034444(), (n, u, v) -> u.add(v));
  }
}
