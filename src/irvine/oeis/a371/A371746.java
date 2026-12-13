package irvine.oeis.a371;

import irvine.oeis.a132.A132323;
import irvine.oeis.cons.RapidProductExpansion;

/**
 * A371746 Decimal expansion of Product_{k&gt;=0} 1 / (1 + 1/3^k).
 * @author Gregory Morse
 */
public class A371746 extends RapidProductExpansion {

  /** Construct the sequence. */
  public A371746() {
    super(0, new A132323().getCR().inverse());
  }
}
