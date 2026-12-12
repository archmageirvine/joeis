package irvine.oeis.a088;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A088743 a(n) = 2*A088023(n) - 1.
 * @author Gregory Morse
 */
public class A088743 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A088743() {
    super(1, new A088023(), k -> k.multiply2().subtract(1));
  }
}
