package irvine.oeis.a132;

import irvine.oeis.cons.RapidProductExpansion;

/**
 * A132024 Decimal expansion of Product_{k&gt;=0} (1-1/(2*8^k)).
 * @author Gregory Morse
 */
public class A132024 extends RapidProductExpansion {

  /** Construct the sequence. */
  public A132024() {
    super(0, geometric(8, 2, -1, 0));
  }
}
