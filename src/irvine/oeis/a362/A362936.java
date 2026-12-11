package irvine.oeis.a362;

import irvine.oeis.a000.A000982;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A362936 a(n) = A000982(n) - A362931(n).
 * @author Gregory Morse
 */
public class A362936 extends PairTransformSequence {

  /** Construct the sequence. */
  public A362936() {
    super(1, new A000982().skip(), new A362931(), (n, u, v) -> u.subtract(v));
  }
}
