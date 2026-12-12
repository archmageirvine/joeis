package irvine.oeis.a124;

import irvine.oeis.transform.PairTransformSequence;

/**
 * A124475 a(n) = 10*A124262(n) - A124262(n+1).
 * @author Gregory Morse
 */
public class A124475 extends PairTransformSequence {

  /** Construct the sequence. */
  public A124475() {
    super(1, new A124262(), new A124262().skip(), (n, u, v) -> u.multiply(10).subtract(v));
  }
}
