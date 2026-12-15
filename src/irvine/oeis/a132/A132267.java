package irvine.oeis.a132;

import irvine.oeis.cons.RapidProductExpansion;

/**
 * A132267 Decimal expansion of Product_{k&gt;0} (1-1/11^k).
 * @author Gregory Morse
 */
public class A132267 extends RapidProductExpansion {

  /** Construct the sequence. */
  public A132267() {
    super(0, geometric(11, 1, -1, 1));
  }
}
