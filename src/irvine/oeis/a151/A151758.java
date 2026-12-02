package irvine.oeis.a151;

import irvine.oeis.a073.A073267;
import irvine.oeis.a209.A209229;
import irvine.oeis.transform.MultiTransformSequence;

/**
 * A151758 G.f.: Theta^2-Theta, where Theta = Sum_{k&gt;=0} x^(2^k).
 * @author Gregory Morse
 */
public class A151758 extends MultiTransformSequence {

  /** Construct the sequence. */
  public A151758() {
    super(0, (self, n) -> self.s(0).subtract(self.s(1)), "", new A073267(), new A209229());
  }
}
