package irvine.oeis.a112;

import irvine.oeis.transform.PairTransformSequence;

/**
 * A112053 a(n) = A112046(2n) - A112046(2n-1) = A112048(n) - A112047(n).
 * @author Gregory Morse
 */
public class A112053 extends PairTransformSequence {

  /** Construct the sequence. */
  public A112053() {
    super(1, new A112048(), new A112047(), (n, u, v) -> u.subtract(v));
  }
}
