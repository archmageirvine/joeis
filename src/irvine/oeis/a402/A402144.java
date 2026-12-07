package irvine.oeis.a402;

import irvine.oeis.a000.A000110;
import irvine.oeis.a000.A000670;
import irvine.oeis.transform.MultiTransformSequence;

/**
 * A402144 Number of finite sequences of length n that cover an initial interval of positive integers but do not have 1-based restricted growth.
 * @author Gregory Morse
 */
public class A402144 extends MultiTransformSequence {

  /** Construct the sequence. */
  public A402144() {
    super(1, (self, n) -> self.s(0).subtract(self.s(1)), "", new A000670(), new A000110());
  }
}
