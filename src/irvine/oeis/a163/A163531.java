package irvine.oeis.a163;

import irvine.oeis.transform.MultiTransformSequence;

/**
 * A163531
 * @author Gregory Morse
 */
public class A163531 extends MultiTransformSequence {

  /** Construct the sequence. */
  public A163531() {
    super(0, (self, n) -> self.s(0).square().add(self.s(1).square()), "", new A163528(), new A163529());
  }
}
