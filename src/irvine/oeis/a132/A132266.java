package irvine.oeis.a132;

import irvine.oeis.cons.RapidProductExpansion;

/**
 * A132266 Decimal expansion of Product_{k&gt;=0} (1 - 1/(2*12^k)).
 * @author Gregory Morse
 */
public class A132266 extends RapidProductExpansion {

  /** Construct the sequence. */
  public A132266() {
    super(0, geometric(12, 2, -1, 0));
  }
}
