package irvine.oeis.a100;

import irvine.oeis.cons.RapidProductExpansion;

/**
 * A100222 Decimal expansion of Product_{k&gt;=1} (1-1/5^k).
 * @author Gregory Morse
 */
public class A100222 extends RapidProductExpansion {

  /** Construct the sequence. */
  public A100222() {
    super(0, geometric(5, 1, -1, 1));
  }
}
