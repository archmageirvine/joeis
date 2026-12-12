package irvine.oeis.a132;

import irvine.oeis.cons.RapidProductExpansion;

/**
 * A132037 Decimal expansion of Product_{k&gt;0} (1-1/9^k).
 * @author Gregory Morse
 */
public class A132037 extends RapidProductExpansion {

  /** Construct the sequence. */
  public A132037() {
    super(0, geometric(9, 1, -1, 1));
  }
}
