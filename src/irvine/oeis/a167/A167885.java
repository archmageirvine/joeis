package irvine.oeis.a167;

import irvine.oeis.transform.PairTransformSequence;

/**
 * A167885 n-th single or isolated number*n-th non-single or nonisolated number.
 * @author Gregory Morse
 */
public class A167885 extends PairTransformSequence {

  /** Construct the sequence. */
  public A167885() {
    super(1, new A167706(), new A167707(), (n, u, v) -> u.multiply(v));
  }
}
