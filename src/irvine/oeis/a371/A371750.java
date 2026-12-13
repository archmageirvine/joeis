package irvine.oeis.a371;

import irvine.oeis.a100.A100222;
import irvine.oeis.cons.RapidProductExpansion;

/**
 * A371750 Decimal expansion of Product_{k&gt;=1} 1 / (1 - 1/5^k).
 * @author Gregory Morse
 */
public class A371750 extends RapidProductExpansion {

  /** Construct the sequence. */
  public A371750() {
    super(1, new A100222().getCR().inverse());
  }
}
