package irvine.oeis.a321;

import irvine.oeis.transform.SingleTransformSequence;

/**
 * A321090 Sequence {a(n), n&gt;=0} satisfying the continued fraction relation: if z = [a(0) + 1; a(1) + 1, a(2) + 1, a(3) + 1, ..., a(n) + 1, ...], then 3*z = [a(0) + 9; a(1) + 11, a(2) + 11, a(3) + 11, ..., a(n) + 11, ...].
 * @author Gregory Morse
 */
public class A321090 extends SingleTransformSequence {

  /** Construct the sequence. */
  public A321090() {
    super(0, (a, n) -> a.subtract(n == 0 ? 2 : 1), new A321091());
  }
}
