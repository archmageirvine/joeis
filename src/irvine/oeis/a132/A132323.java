package irvine.oeis.a132;

import irvine.oeis.cons.RapidProductExpansion;

/**
 * A132323 Decimal expansion of Product_{k&gt;=0} (1+1/3^k).
 * @author Gregory Morse
 */
public class A132323 extends RapidProductExpansion {

  /** Construct the sequence. */
  public A132323() {
    super(1, geometric(3, 1, 1, 0));
  }
}
