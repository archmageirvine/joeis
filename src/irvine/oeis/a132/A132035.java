package irvine.oeis.a132;

import irvine.oeis.cons.RapidProductExpansion;

/**
 * A132035 Decimal expansion of Product_{k&gt;0} (1-1/7^k).
 * @author Gregory Morse
 */
public class A132035 extends RapidProductExpansion {

  /** Construct the sequence. */
  public A132035() {
    super(0, geometric(7, 1, -1, 1));
  }
}
