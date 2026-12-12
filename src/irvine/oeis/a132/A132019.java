package irvine.oeis.a132;

import irvine.oeis.cons.RapidProductExpansion;

/**
 * A132019 Decimal expansion of Product_{k&gt;=0} 1-1/(2*3^k).
 * @author Gregory Morse
 */
public class A132019 extends RapidProductExpansion {

  /** Construct the sequence. */
  public A132019() {
    super(0, geometric(3, 2, -1, 0));
  }
}
