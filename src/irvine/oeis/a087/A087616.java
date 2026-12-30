package irvine.oeis.a087;

import irvine.oeis.a000.A000273;
import irvine.oeis.transform.MultiTransformSequence;

/**
 * A087616 Number of unlabeled cyclic preferences/voting outcomes, indifference and undecidedness/incompleteness permitted (Social Choice Theory).
 * @author Gregory Morse
 */
public class A087616 extends MultiTransformSequence {

  /** Construct the sequence. */
  public A087616() {
    super(1, (self, n) -> self.s(0).subtract(self.s(1)), "", new A000273(), new A087614());
  }
}
