package irvine.oeis.a167;

import irvine.oeis.transform.PairTransformSequence;

/**
 * A167886 n-th single or isolated number minus n-th non-single or nonisolated number.
 * @author Gregory Morse
 */
public class A167886 extends PairTransformSequence {

  /** Construct the sequence. */
  public A167886() {
    super(1, new A167706(), new A167707(), (n, u, v) -> u.subtract(v));
  }
}
