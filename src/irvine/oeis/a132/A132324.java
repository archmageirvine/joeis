package irvine.oeis.a132;

import irvine.oeis.cons.RapidProductExpansion;

/**
 * A132324 Decimal expansion of Product_{k&gt;=1} (1+1/3^k).
 * @author Gregory Morse
 */
public class A132324 extends RapidProductExpansion {

  /** Construct the sequence. */
  public A132324() {
    super(1, geometric(3, 1, 1, 1));
  }
}
