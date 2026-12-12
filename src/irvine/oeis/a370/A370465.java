package irvine.oeis.a370;

import irvine.oeis.cons.RapidProductExpansion;

/**
 * A370465 Decimal expansion of Product_{k&gt;=2} 1 / (1 - 1/(2*k-1)!!).
 * @author Gregory Morse
 */
public class A370465 extends RapidProductExpansion {

  /** Construct the sequence. */
  public A370465() {
    super(1, new A370424().getCR().inverse());
  }
}
