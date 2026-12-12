package irvine.oeis.a132;

import irvine.oeis.cons.RapidProductExpansion;

/**
 * A132326 Decimal expansion of Product_{k&gt;=1} (1+1/10^k).
 * @author Gregory Morse
 */
public class A132326 extends RapidProductExpansion {

  /** Construct the sequence. */
  public A132326() {
    super(1, geometric(10, 1, 1, 1));
  }
}
