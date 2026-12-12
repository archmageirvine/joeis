package irvine.oeis.a132;

import irvine.oeis.cons.RapidProductExpansion;

/**
 * A132025 Decimal expansion of Product_{k&gt;=0} 1-1/(2*9^k).
 * @author Gregory Morse
 */
public class A132025 extends RapidProductExpansion {

  /** Construct the sequence. */
  public A132025() {
    super(0, geometric(9, 2, -1, 0));
  }
}
