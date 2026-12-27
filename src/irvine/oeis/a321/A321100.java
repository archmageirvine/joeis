package irvine.oeis.a321;

import irvine.math.z.Z;
import irvine.oeis.transform.SingleTransformSequence;

/**
 * A321100 Sequence {a(n), n&gt;=0} satisfying the continued fraction relation: if z = [a(0) + 1; a(1) + 1, a(2) + 1, a(3) + 1, ..., a(n) + 1, ...], then 7*z = [a(0) + 9; a(1) + 11, a(2) + 11, a(3) + 11, ..., a(n) + 11, ...].
 * @author Gregory Morse
 */
public class A321100 extends SingleTransformSequence {

  /** Construct the sequence. */
  public A321100() {
    super(0, (a, n) -> Z.TWO.subtract(a), new A321090());
  }
}
