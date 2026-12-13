package irvine.oeis.a370;

import irvine.oeis.a369.A369994;
import irvine.oeis.cons.RapidProductExpansion;

/**
 * A370413 Decimal expansion of Product_{k&gt;=2} 1 / (1 - 1/k!!).
 * @author Gregory Morse
 */
public class A370413 extends RapidProductExpansion {

  /** Construct the sequence. */
  public A370413() {
    super(1, new A369994().getCR().inverse());
  }
}
