package irvine.oeis.a155;

import irvine.oeis.IntersectionSequence;
import irvine.oeis.a000.A000404;
import irvine.oeis.a154.A154777;

/**
 * A155561 Intersection of A000404 and A154777: N = a^2 + b^2 = c^2 + 2d^2 with a,b,c,d&gt;0.
 * @author Gregory Morse
 */
public class A155561 extends IntersectionSequence {

  /** Construct the sequence. */
  public A155561() {
    super(1, new A000404(), new A154777());
  }
}
