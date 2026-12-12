package irvine.oeis.a362;

import irvine.oeis.transform.PairTransformSequence;

/**
 * A362932 a(n) = A132188(n) - A362931(n).
 * @author Gregory Morse
 */
public class A362932 extends PairTransformSequence {

  /** Construct the sequence. */
  public A362932() {
    super(1, A362931.geometricMeanCount(), new A362931(), (n, u, v) -> u.subtract(v));
  }
}
