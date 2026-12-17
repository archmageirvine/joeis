package irvine.oeis.a235;

import irvine.math.q.Q;

/**
 * A235124 The rounded harmonic index of the rooted tree with Matula number n (n&gt;=2).
 * @author Gregory Morse
 */
public class A235124 extends A235123 {

  /** Construct the sequence. */
  public A235124() {
    super(2, (x, y) -> new Q(2, x + y).square());
  }
}
