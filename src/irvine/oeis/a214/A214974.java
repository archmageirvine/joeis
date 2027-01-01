package irvine.oeis.a214;

import irvine.oeis.Combiner;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a007.A007895;
import irvine.oeis.a116.A116543;

/**
 * A214974 Numbers k for which A116543(k) = A007895(k); i.e., the Lucas and Zeckendorf representations of k have the same length.
 * @author Gregory Morse
 */
public class A214974 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A214974() {
    super(1, 1, new Combiner(new A116543(), new A007895(), Combiner.SUBTRACT).skip(), 0);
  }
}
