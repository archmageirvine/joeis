package irvine.oeis.a255;

import irvine.oeis.transform.PairTransformSequence;

/**
 * A255124 a(n) = A255055(n) - A255056(n).
 * @author Gregory Morse
 */
public class A255124 extends PairTransformSequence {

  /** Construct the sequence. */
  public A255124() {
    super(0, new A255055(), new A255056(), (n, u, v) -> u.subtract(v));
  }
}
