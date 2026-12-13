package irvine.oeis.a100;

import irvine.oeis.cons.RapidProductExpansion;

/**
 * A100221 Decimal expansion of Product_{k&gt;=1} (1-1/4^k).
 * @author Gregory Morse
 */
public class A100221 extends RapidProductExpansion {

  /** Construct the sequence. */
  public A100221() {
    super(0, geometric(4, 1, -1, 1));
  }
}
