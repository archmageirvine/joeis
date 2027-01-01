package irvine.oeis.a214;

import irvine.oeis.Combiner;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a007.A007895;
import irvine.oeis.a116.A116543;

/**
 * A214976 Numbers k for which A116543(k) &gt; A007895(k); i.e., the Lucas representation of k is longer than the Zeckendorf representation.
 * @author Gregory Morse
 */
public class A214976 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A214976() {
    super(1, 0, new Combiner(new A116543(), new A007895(), Combiner.SUBTRACT), v -> v.signum() > 0);
  }
}
