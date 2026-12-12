package irvine.oeis.a132;

import irvine.oeis.cons.RapidProductExpansion;

/**
 * A132034 Decimal expansion of Product_{k&gt;0} (1-1/6^k).
 * @author Gregory Morse
 */
public class A132034 extends RapidProductExpansion {

  /** Construct the sequence. */
  public A132034() {
    super(0, geometric(6, 1, -1, 1));
  }
}
