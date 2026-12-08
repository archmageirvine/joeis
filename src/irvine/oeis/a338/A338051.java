package irvine.oeis.a338;

import irvine.oeis.a336.A336957;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A338051 a(n) = A336957(n) - n.
 * @author Gregory Morse
 */
public class A338051 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A338051() {
    super(1, new A336957(), (n, k) -> k.subtract(n));
  }
}
