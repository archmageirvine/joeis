package irvine.oeis.a140;

import irvine.oeis.a000.A000088;
import irvine.oeis.a134.A134964;
import irvine.oeis.transform.MultiTransformSequence;

/**
 * A140637 Number of unlabeled graphs of positive excess with n nodes.
 * @author Gregory Morse
 */
public class A140637 extends MultiTransformSequence {

  /** Construct the sequence. */
  public A140637() {
    super(1, (self, n) -> self.s(0).subtract(self.s(1)), "", new A000088(), new A134964());
  }
}
