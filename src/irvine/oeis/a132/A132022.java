package irvine.oeis.a132;

import irvine.oeis.cons.RapidProductExpansion;

/**
 * A132022 Decimal expansion of Product_{k&gt;=0} (1 - 1/(2*6^k)).
 * @author Gregory Morse
 */
public class A132022 extends RapidProductExpansion {

  /** Construct the sequence. */
  public A132022() {
    super(0, geometric(6, 2, -1, 0));
  }
}
