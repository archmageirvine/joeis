package irvine.oeis.a132;

import irvine.oeis.cons.RapidProductExpansion;

/**
 * A132038 Decimal expansion of Product_{k&gt;0} (1-1/10^k).
 * @author Gregory Morse
 */
public class A132038 extends RapidProductExpansion {

  /** Construct the sequence. */
  public A132038() {
    super(0, geometric(10, 1, -1, 1));
  }
}
