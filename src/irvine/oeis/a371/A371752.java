package irvine.oeis.a371;

import irvine.oeis.cons.RapidProductExpansion;

/**
 * A371752 Decimal expansion of Product_{k&gt;=0} 1 / (1 + 1/5^k).
 * @author Gregory Morse
 */
public class A371752 extends RapidProductExpansion {

  /** Construct the sequence. */
  public A371752() {
    super(0, new A371751().getCR().inverse());
  }
}
