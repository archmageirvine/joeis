package irvine.oeis.a371;

import irvine.oeis.cons.RapidProductExpansion;

/**
 * A371751 Decimal expansion of Product_{k&gt;=0} (1 + 1/5^k).
 * @author Gregory Morse
 */
public class A371751 extends RapidProductExpansion {

  /** Construct the sequence. */
  public A371751() {
    super(1, geometric(5, 1, 1, 0));
  }
}
