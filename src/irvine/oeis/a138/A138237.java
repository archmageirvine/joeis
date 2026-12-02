package irvine.oeis.a138;

import irvine.oeis.a005.A005195;
import irvine.oeis.a134.A134964;
import irvine.oeis.transform.MultiTransformSequence;

/**
 * A138237 Number of unlabeled graphs with at least one cycle in which every connected component has at most one cycle.
 * @author Gregory Morse
 */
public class A138237 extends MultiTransformSequence {

  /** Construct the sequence. */
  public A138237() {
    super(3, (self, n) -> self.s(0).subtract(self.s(1)), "", new A134964(), new A005195());
  }
}
