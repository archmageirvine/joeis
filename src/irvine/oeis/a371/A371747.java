package irvine.oeis.a371;

import irvine.oeis.a100.A100221;
import irvine.oeis.cons.RapidProductExpansion;

/**
 * A371747 Decimal expansion of Product_{k&gt;=1} 1 / (1 - 1/4^k).
 * @author Gregory Morse
 */
public class A371747 extends RapidProductExpansion {

  /** Construct the sequence. */
  public A371747() {
    super(1, new A100221().getCR().inverse());
  }
}
