package irvine.oeis.a344;

import irvine.oeis.a058.A058696;
import irvine.oeis.transform.MultiTransformSequence;

/**
 * A344743 Number of integer partitions of 2n with reverse-alternating sum &lt; 0.
 * @author Gregory Morse
 */
public class A344743 extends MultiTransformSequence {

  /** Construct the sequence. */
  public A344743() {
    super(0, (self, n) -> self.s(0).subtract(self.s(1)), "", new A058696(), new A344611());
  }
}
