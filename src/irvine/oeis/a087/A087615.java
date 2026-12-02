package irvine.oeis.a087;

import irvine.oeis.a053.A053763;
import irvine.oeis.transform.MultiTransformSequence;

/**
 * A087615 Number of labeled cyclic preferences/voting outcomes, indifference and undecidedness/incompleteness permitted (Social Choice Theory).
 * @author Gregory Morse
 */
public class A087615 extends MultiTransformSequence {

  /** Construct the sequence. */
  public A087615() {
    super(1, (self, n) -> self.s(0).subtract(self.s(1)), "", new A053763(), new A087613());
  }
}
