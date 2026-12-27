package irvine.oeis.a380;

import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitOrdinarySum;

/**
 * A380061 G.f. A(x) satisfies 1 + 2*A(x) = Sum_{n&gt;=0} (x + A(x)^n)^n.
 * @author Gregory Morse
 */
public class A380061 extends ImplicitOrdinarySum {

  /** Construct the sequence. */
  public A380061() {
    this(1);
  }

  /**
   * Construct the sequence.
   * @param m multiplier of A(x)^n
   */
  protected A380061(final int m) {
    // Removing the initial x gives B = A/x with B(0) = 1.
    super((k, s) -> RING.pow(RING.add(RING.one(), RING.shift(RING.multiply(RING.pow(s, k + 1), Z.valueOf(m)), k)), k + 1));
    setOffset(1);
  }
}
