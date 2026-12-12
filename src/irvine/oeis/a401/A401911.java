package irvine.oeis.a401;

import irvine.oeis.a000.A000027;
import irvine.oeis.a342.A342001;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A401911 The greatest common divisor of n and A342001(n), where A342001(n) = A003415(n)/A003557(n).
 * @author Gregory Morse
 */
public class A401911 extends PairTransformSequence {

  /** Construct the sequence. */
  public A401911() {
    super(1, new A000027(), new A342001(), (k, n, d) -> n.gcd(d));
  }
}
