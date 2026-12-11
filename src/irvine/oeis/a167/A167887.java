package irvine.oeis.a167;

import irvine.oeis.transform.PairTransformSequence;

/**
 * A167887 n-th single or isolated number plus n-th non-single or nonisolated number.
 * @author Gregory Morse
 */
public class A167887 extends PairTransformSequence {

  /** Construct the sequence. */
  public A167887() {
    super(1, new A167706(), new A167707(), (n, u, v) -> u.add(v));
  }
}
