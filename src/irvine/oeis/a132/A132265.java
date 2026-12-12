package irvine.oeis.a132;

import irvine.oeis.cons.RapidProductExpansion;

/**
 * A132265 Decimal expansion of Product_{k&gt;=0} (1 - 1/(2*11^k)).
 * @author Gregory Morse
 */
public class A132265 extends RapidProductExpansion {

  /** Construct the sequence. */
  public A132265() {
    super(0, geometric(11, 2, -1, 0));
  }
}
