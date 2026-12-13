package irvine.oeis.a132;

import irvine.oeis.cons.RapidProductExpansion;

/**
 * A132021 Decimal expansion of Product_{k&gt;=0} 1-1/(2*5^k).
 * @author Gregory Morse
 */
public class A132021 extends RapidProductExpansion {

  /** Construct the sequence. */
  public A132021() {
    super(0, geometric(5, 2, -1, 0));
  }
}
