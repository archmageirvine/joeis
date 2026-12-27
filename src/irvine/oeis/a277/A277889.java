package irvine.oeis.a277;

import irvine.oeis.a276.A276573;
import irvine.oeis.transform.MultiTransformSequence;

/**
 * A277889 After zero, excess of the odd terms in A276573 (the infinite trunk of least squares beanstalk) over the even terms.
 * @author Gregory Morse
 */
public class A277889 extends MultiTransformSequence {

  /** Construct the sequence. */
  public A277889() {
    super(0, (self, n) -> self.a(n - 1).add(self.s(0).isEven() ? -1 : 1), "0", new A276573());
  }
}
