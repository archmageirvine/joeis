package irvine.oeis.a132;

import irvine.oeis.cons.RapidProductExpansion;

/**
 * A132036 Decimal expansion of Product_{k&gt;0} (1 - 1/8^k).
 * @author Gregory Morse
 */
public class A132036 extends RapidProductExpansion {

  /** Construct the sequence. */
  public A132036() {
    super(0, geometric(8, 1, -1, 1));
  }
}
