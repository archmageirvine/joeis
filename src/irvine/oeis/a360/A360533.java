package irvine.oeis.a360;

import irvine.oeis.a000.A000040;
import irvine.oeis.transform.SingleTransformSequence;

/**
 * A360533 a(n) = index of the diagonal of the natural number array, A000027, that includes prime(n). See Comments.
 * @author Gregory Morse
 */
public class A360533 extends SingleTransformSequence {

  /** Construct the sequence. */
  public A360533() {
    super(1, (p, n) -> p.multiply(8).subtract(7).sqrt().add(1).divide2().square().add(1).subtract(p.multiply2()), new A000040());
  }
}
