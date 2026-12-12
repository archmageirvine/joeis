package irvine.oeis.a370;

import irvine.oeis.cons.RapidProductExpansion;

/**
 * A370468 Decimal expansion of Product_{k&gt;=2} 1 / (1 - 1/k^k).
 * @author Gregory Morse
 */
public class A370468 extends RapidProductExpansion {

  /** Construct the sequence. */
  public A370468() {
    super(1, new A370467().getCR().inverse());
  }
}
