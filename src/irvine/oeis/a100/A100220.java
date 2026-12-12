package irvine.oeis.a100;

import irvine.oeis.cons.RapidProductExpansion;

/**
 * A100220 Decimal expansion of Product_{k&gt;=1} (1 - 1/3^k).
 * @author Gregory Morse
 */
public class A100220 extends RapidProductExpansion {

  /** Construct the sequence. */
  public A100220() {
    super(0, geometric(3, 1, -1, 1));
  }
}
