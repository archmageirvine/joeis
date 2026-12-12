package irvine.oeis.a088;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A088744 a(n) = 3*A088023(n) - 2.
 * @author Gregory Morse
 */
public class A088744 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A088744() {
    super(1, new A088023(), k -> k.multiply(3).subtract(2));
  }
}
