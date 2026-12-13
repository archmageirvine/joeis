package irvine.oeis.a163;

import irvine.oeis.transform.MultiTransformSequence;

/**
 * A163531 The square of the distance from the origin to the n-th point in the Peano curve A163334.
 * @author Gregory Morse
 */
public class A163531 extends MultiTransformSequence {

  /** Construct the sequence. */
  public A163531() {
    super(0, (self, n) -> self.s(0).square().add(self.s(1).square()), "", new A163528(), new A163529());
  }
}
