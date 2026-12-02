package irvine.oeis.a243;

import irvine.oeis.a001.A001349;
import irvine.oeis.a088.A088741;
import irvine.oeis.transform.MultiTransformSequence;

/**
 * A243241 Number of connected simple graphs on n nodes that are not strongly regular.
 * @author Gregory Morse
 */
public class A243241 extends MultiTransformSequence {

  /** Construct the sequence. */
  public A243241() {
    super(1, (self, n) -> self.s(0).subtract(self.s(1)), "", new A001349(), new A088741());
  }
}
