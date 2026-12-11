package irvine.oeis.a362;

import irvine.oeis.a000.A000982;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A362934 a(n) = A000982(n) - A132188(n).
 * @author Gregory Morse
 */
public class A362934 extends PairTransformSequence {

  /** Construct the sequence. */
  public A362934() {
    super(1, new A000982().skip(), A362931.geometricMeanCount(), (n, u, v) -> u.subtract(v));
  }
}
