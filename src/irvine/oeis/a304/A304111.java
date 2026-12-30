package irvine.oeis.a304;

import irvine.oeis.PrependSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A304111 Partial sums of f(n) = (-1)^(1-A304109(n)).
 * @author Gregory Morse
 */
public class A304111 extends PrependSequence {

  /** Construct the sequence. */
  public A304111() {
    super(0, new SimpleTransformSequence(1, new A304110(), (n, v) -> v.multiply2().subtract(n)), 0);
  }
}
