package irvine.oeis.a132;

import irvine.oeis.cons.RapidProductExpansion;

/**
 * A132023 Decimal expansion of Product_{k&gt;=0} 1-1/(2*7^k).
 * @author Gregory Morse
 */
public class A132023 extends RapidProductExpansion {

  /** Construct the sequence. */
  public A132023() {
    super(0, geometric(7, 2, -1, 0));
  }
}
