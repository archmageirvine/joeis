package irvine.oeis.a370;

import irvine.oeis.a100.A100220;
import irvine.oeis.cons.RapidProductExpansion;

/**
 * A370466 Decimal expansion of Product_{k&gt;=1} 1 / (1 - 1/3^k).
 * @author Gregory Morse
 */
public class A370466 extends RapidProductExpansion {

  /** Construct the sequence. */
  public A370466() {
    super(1, new A100220().getCR().inverse());
  }
}
