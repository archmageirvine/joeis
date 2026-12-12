package irvine.oeis.a132;

import irvine.oeis.cons.RapidProductExpansion;

/**
 * A132026 Decimal expansion of Product_{k&gt;=0} (1 - 1/(2*10^k)).
 * @author Gregory Morse
 */
public class A132026 extends RapidProductExpansion {

  /** Construct the sequence. */
  public A132026() {
    super(0, geometric(10, 2, -1, 0));
  }
}
